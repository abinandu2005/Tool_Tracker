package com.toollib.service;

import java.sql.Connection;
import java.sql.Date;
import java.util.List;

import com.toollib.bean.Member;
import com.toollib.bean.ToolLoan;
import com.toollib.dao.MemberDAO;
import com.toollib.dao.ToolLoanDAO;
import com.toollib.util.ActiveLoansExistException;
import com.toollib.util.DBUtil;
import com.toollib.util.OutstandingFineExistsException;
import com.toollib.util.ValidationException;

public class ToolLibraryService {

    private MemberDAO memberDAO = new MemberDAO();
    private ToolLoanDAO toolLoanDAO = new ToolLoanDAO();

    public Member viewMemberDetails(String memberID) throws ValidationException {
        if (memberID == null || memberID.trim().equals("")) {
            throw new ValidationException();
        }
        return memberDAO.findMember(memberID);
    }

    public List<Member> viewMembersByStatus(String membershipStatus) {
        return memberDAO.viewMembersByStatus(membershipStatus);
    }

    public boolean registerNewMember(Member member) throws ValidationException {

        if (member == null) {
            throw new ValidationException();
        }

        if (member.getMemberID() == null || member.getMemberID().trim().equals("")
                || member.getMemberName() == null || member.getMemberName().trim().equals("")
                || member.getFlatOrHouseNo() == null || member.getFlatOrHouseNo().trim().equals("")
                || member.getBlockOrTower() == null || member.getBlockOrTower().trim().equals("")
                || member.getContactNumber() == null || member.getContactNumber().trim().equals("")
                || member.getJoinedDate() == null) {
            throw new ValidationException();
        }

        if (member.getMaxConcurrentLoans() < 0
                || member.getSecurityDepositAmount() < 0
                || member.getOutstandingFineAmount() < 0) {
            throw new ValidationException();
        }

        if (member.getMembershipStatus() == null) {
            member.setMembershipStatus("ACTIVE");
        }

        Member existing = memberDAO.findMember(member.getMemberID());
        if (existing != null) {
            throw new ValidationException();
        }

        return memberDAO.insertMember(member);
    }

    public List<ToolLoan> listActiveLoansByMember(String memberID) {
        return toolLoanDAO.findActiveLoansByMember(memberID);
    }

    public List<ToolLoan> listOverdueLoans(Date referenceDate) {
        return toolLoanDAO.findOverdueLoansByDate(referenceDate);
    }

    public boolean issueToolLoan(String memberID, String toolName, String toolCategory,
                                 Date loanDate, Date dueDate,
                                 double dailyUsageFee, double lateFeePerDay,
                                 String remarks, int maxAllowedOutstandingFine) throws ValidationException {

        if (memberID == null || memberID.trim().equals("")|| toolName == null || toolName.trim().equals("")|| toolCategory == null || toolCategory.trim().equals("")|| loanDate == null || dueDate == null|| dailyUsageFee < 0 || lateFeePerDay < 0|| dueDate.before(loanDate)) {
            throw new ValidationException();
        }

        Member member = memberDAO.findMember(memberID);
        if (member == null) {
            return false;
        }

        if (!"ACTIVE".equals(member.getMembershipStatus())) {
            throw new ValidationException();
        }

        int activeCount = memberDAO.countActiveLoansForMember(memberID);
        if (activeCount >= member.getMaxConcurrentLoans()) {
            throw new ValidationException();
        }

        if (member.getOutstandingFineAmount() > maxAllowedOutstandingFine) {
            throw new ValidationException();
        }

        Connection con = null;
        try {
            con = DBUtil.getDBConnection();
            con.setAutoCommit(false);

            int loanID = toolLoanDAO.generateLoanID();

            ToolLoan loan = new ToolLoan();
            loan.setLoanID(loanID);
            loan.setMemberID(memberID);
            loan.setToolName(toolName);
            loan.setToolCategory(toolCategory);
            loan.setLoanDate(loanDate);
            loan.setDueDate(dueDate);
            loan.setLoanStatus("ACTIVE");
            loan.setDailyUsageFee(dailyUsageFee);
            loan.setLateFeePerDay(lateFeePerDay);
            loan.setCalculatedLateFeeAmount(0.0);
            loan.setRemarks(remarks);

            boolean inserted = toolLoanDAO.insertLoan(loan);

            if (inserted) {
                con.commit();
                return true;
            } else {
                con.rollback();
            }
        } catch (Exception e) {
            try { con.rollback(); } catch (Exception ex) {}
        } finally {
            try { con.setAutoCommit(true); con.close(); } catch (Exception e) {}
        }
        return false;
    }

    public boolean recordToolReturn(int loanID, Date returnDate,
                                    double lateFeePerDayOverride, String remarks) throws ValidationException {

        if (loanID <= 0 || returnDate == null) {
            throw new ValidationException();
        }

        ToolLoan loan = toolLoanDAO.findLoan(loanID);
        if (loan == null) {
            return false;
        }

        if (!"ACTIVE".equals(loan.getLoanStatus())) {
            throw new ValidationException();
        }

        Member member = memberDAO.findMember(loan.getMemberID());
        if (member == null) {
            return false;
        }

        double effectiveLateFee = lateFeePerDayOverride >= 0
                ? lateFeePerDayOverride
                : loan.getLateFeePerDay();

        long lateDays = 0;
        if (returnDate.after(loan.getDueDate())) {
            long diff = returnDate.getTime() - loan.getDueDate().getTime();
            lateDays = diff / (1000 * 60 * 60 * 24);
        }

        double lateFeeAmount = lateDays * effectiveLateFee;

        Connection con = null;
        try {
            con = DBUtil.getDBConnection();
            con.setAutoCommit(false);

            toolLoanDAO.updateLoanReturnInfo(
                    loanID, returnDate, "RETURNED", lateFeeAmount, remarks);

            if (lateFeeAmount > 0) {
                double newFine = member.getOutstandingFineAmount() + lateFeeAmount;
                memberDAO.updateOutstandingFine(member.getMemberID(), newFine);
            }

            con.commit();
            return true;

        } catch (Exception e) {
            try { con.rollback(); } catch (Exception ex) {}
        } finally {
            try { con.setAutoCommit(true); con.close(); } catch (Exception e) {}
        }
        return false;
    }

    public boolean deactivateMember(String memberID, Date deactivatedDate, String reason) throws ActiveLoansExistException, OutstandingFineExistsException, ValidationException {

        if (memberID == null || memberID.trim().equals("")
                || reason == null || reason.trim().equals("")
                || deactivatedDate == null) {
            throw new ValidationException();
        }

        Member member = memberDAO.findMember(memberID);
        if (member == null) {
            return false;
        }

        int activeLoans = memberDAO.countActiveLoansForMember(memberID);
        if (activeLoans > 0) {
            throw new ActiveLoansExistException();
        }

        if (member.getOutstandingFineAmount() > 0) {
            throw new OutstandingFineExistsException();
        }

        return memberDAO.updateMembershipStatusAndDeactivation(
                memberID, "INACTIVE", deactivatedDate, reason);
    }
}
