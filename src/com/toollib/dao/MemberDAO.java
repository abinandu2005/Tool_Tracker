package com.toollib.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.toollib.bean.Member;
import com.toollib.util.DBUtil;

public class MemberDAO {
	
	public Member findMember(String memberID) {
		Member member = null;
        String sql = "SELECT * FROM MEMBER_TBL WHERE MEMBER_ID = ?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, memberID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                member = new Member();
                member.setMemberID(rs.getString("MEMBER_ID"));
                member.setMemberName(rs.getString("MEMBER_NAME"));
                member.setMembershipStatus(rs.getString("MEMBERSHIP_STATUS"));
                member.setOutstandingFineAmount(rs.getDouble("OUTSTANDING_FINE_AMOUNT"));
                member.setMaxConcurrentLoans(rs.getInt("MAX_CONCURRENT_LOANS"));
            }
        } catch (Exception e) {
            System.out.print(e);
        }
        return member;
	}

	public java.util.List<Member> viewMembersByStatus(String membershipStatus){
		List<Member> list = new ArrayList<>();
        String sql;

        if (membershipStatus == null || membershipStatus.equalsIgnoreCase("ALL")) {
            sql = "SELECT * FROM MEMBER_TBL";
        } else {
            sql = "SELECT * FROM MEMBER_TBL WHERE MEMBERSHIP_STATUS = ?";
        }

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (membershipStatus != null && !membershipStatus.equalsIgnoreCase("ALL")) {
                ps.setString(1, membershipStatus);
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Member m = new Member();
                m.setMemberID(rs.getString("MEMBER_ID"));
                m.setMemberName(rs.getString("MEMBER_NAME"));
                m.setMembershipStatus(rs.getString("MEMBERSHIP_STATUS"));
                list.add(m);
            }
        } catch (Exception e) {
            System.out.print(e);
        }
        return list;
		 
	}

	public boolean insertMember(Member member) {
		String sql = "INSERT INTO MEMBER_TBL (MEMBER_ID, MEMBER_NAME, FLAT_HOUSE_NO, BLOCK_TOWER, "
                + "CONTACT_NUMBER, EMAIL, MAX_CONCURRENT_LOANS, SECURITY_DEPOSIT_AMOUNT, "
                + "OUTSTANDING_FINE_AMOUNT, MEMBERSHIP_STATUS, JOINED_DATE) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

     try (Connection con = DBUtil.getDBConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, member.getMemberID());
         ps.setString(2, member.getMemberName());
         ps.setString(3, member.getFlatOrHouseNo());
         ps.setString(4, member.getBlockOrTower());
         ps.setString(5, member.getContactNumber());
         ps.setString(6, member.getEmail());
         ps.setInt(7, member.getMaxConcurrentLoans());
         ps.setDouble(8, member.getSecurityDepositAmount());
         ps.setDouble(9, member.getOutstandingFineAmount());
         ps.setString(10, member.getMembershipStatus());
         ps.setDate(11, member.getJoinedDate());

         return ps.executeUpdate() == 1;
     } catch (Exception e) {
         System.out.print(e);
     }
     return false;
		
	}

	public boolean updateMembershipStatusAndDeactivation(String memberID,String newStatus,java.sql.Date deactivatedDate,String deactivatedReason) {
		String sql = "UPDATE MEMBER_TBL SET MEMBERSHIP_STATUS=?, "
                + "DEACTIVATED_DATE=?, DEACTIVATED_REASON=? "
                + "WHERE MEMBER_ID=?";

     try (Connection con = DBUtil.getDBConnection();
          PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, newStatus);
         ps.setDate(2, deactivatedDate);
         ps.setString(3, deactivatedReason);
         ps.setString(4, memberID);

         return ps.executeUpdate() == 1;
     } catch (Exception e) {
         System.out.print(e);
     }
     return false;
	}

	public boolean updateOutstandingFine(String memberID,double newOutstandingFine) {
		String sql = "UPDATE MEMBER_TBL SET OUTSTANDING_FINE_AMOUNT=? WHERE MEMBER_ID=?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newOutstandingFine);
            ps.setString(2, memberID);

            return ps.executeUpdate() == 1;
        } catch (Exception e) {
            System.out.print(e);
        }
        return false;
	}

	public int countActiveLoansForMember(String memberID) {
	    int count = 0;
	    String sql = "SELECT COUNT(*) FROM TOOL_LOAN_TBL WHERE MEMBER_ID=? AND LOAN_STATUS='ACTIVE'";

	    try (Connection con = DBUtil.getDBConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, memberID);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            count = rs.getInt(1);
	        }

	    } catch (Exception e) {
	        count = 0;
	    }
	    return count;
	}


}


