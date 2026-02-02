package com.toollib.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.toollib.bean.ToolLoan;
import com.toollib.util.DBUtil;

public class ToolLoanDAO {
	public int generateLoanID() {
		Connection connection =DBUtil.getDBConnection();
		String query="select MAX(LOAN_ID)+1 as New_Tool_ID from TOOL_LOAN_TBL";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			if (rs.next()) {
				int seqNumber=rs.getInt(1);
				if (rs.wasNull()) {
					return 1;
				}
				return seqNumber;
			}
			return 1;
			}
		catch(SQLException e) {
			e.printStackTrace();
			return 1;
		}
		
	}

	public boolean insertLoan(ToolLoan loan) {
		Connection connection =DBUtil.getDBConnection();
		String query="INSERT INTO TOOL_LOAN_TBL (LOAN_ID, MEMBER_ID, TOOL_NAME, TOOL_CATEGORY, LOAN_DATE, DUE_DATE, LOAN_STATUS, DAILY_USAGE_FEE, LATE_FEE_PER_DAY, CALCULATED_LATE_FEE_AMOUNT, REMARKS) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			PreparedStatement ps=connection.prepareStatement(query);
			ps.setInt(1, loan.getLoanID());
            ps.setString(2, loan.getMemberID());
            ps.setString(3, loan.getToolName());
            ps.setString(4, loan.getToolCategory());
            ps.setDate(5, loan.getLoanDate());
            ps.setDate(6, loan.getDueDate());
            ps.setString(7, loan.getLoanStatus());
            ps.setDouble(8, loan.getDailyUsageFee());
            ps.setDouble(9, loan.getLateFeePerDay());
            ps.setDouble(10, loan.getCalculatedLateFeeAmount());
            ps.setString(11, loan.getRemarks());
			
			int rowsAffected = ps.executeUpdate();
			return rowsAffected == 1;
			
			}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
		
	}

	public ToolLoan findLoan(int loanID) {
		Connection connection =DBUtil.getDBConnection();
		String sql = "SELECT * FROM TOOL_LOAN_TBL WHERE LOAN_ID=?";
		ToolLoan loan = null;
        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, loanID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                loan = new ToolLoan();
                loan.setLoanID(rs.getInt("LOAN_ID"));
                loan.setMemberID(rs.getString("MEMBER_ID"));
                loan.setToolName(rs.getString("TOOL_NAME"));
                loan.setLoanStatus(rs.getString("LOAN_STATUS"));	
			}
            }
		catch(SQLException e) {
			e.printStackTrace();
			
		}
		return loan;
	}

	public java.util.List<ToolLoan> findActiveLoansByMember(String memberID){
		List<ToolLoan> list = new ArrayList<>();
        String sql = "SELECT * FROM TOOL_LOAN_TBL WHERE MEMBER_ID=? AND LOAN_STATUS='ACTIVE'";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, memberID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ToolLoan loan = new ToolLoan();
                loan.setLoanID(rs.getInt("LOAN_ID"));
                loan.setToolName(rs.getString("TOOL_NAME"));
                list.add(loan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
		
	}

	public java.util.List<ToolLoan> findOverdueLoansByDate(java.sql.Date referenceDate){
		List<ToolLoan> list = new ArrayList<>();
        String sql = "SELECT * FROM TOOL_LOAN_TBL "
                   + "WHERE LOAN_STATUS='ACTIVE' AND DUE_DATE < ?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, referenceDate);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ToolLoan loan = new ToolLoan();
                loan.setLoanID(rs.getInt("LOAN_ID"));
                loan.setMemberID(rs.getString("MEMBER_ID"));
                list.add(loan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
	}

	public boolean updateLoanReturnInfo(int loanID,java.sql.Date returnDate,String newStatus,double lateFeeAmount,String remarks) {

    String sql = "UPDATE TOOL_LOAN_TBL SET RETURN_DATE=?, "
               + "LOAN_STATUS=?, CALCULATED_LATE_FEE_AMOUNT=?, REMARKS=? "
               + "WHERE LOAN_ID=?";

    try (Connection con = DBUtil.getDBConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setDate(1, returnDate);
        ps.setString(2, newStatus);
        ps.setDouble(3, lateFeeAmount);
        ps.setString(4, remarks);
        ps.setInt(5, loanID);

        return ps.executeUpdate() == 1;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

}

