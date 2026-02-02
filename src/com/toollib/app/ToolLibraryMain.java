package com.toollib.app;

import com.toollib.bean.Member;
import com.toollib.service.ToolLibraryService;
import com.toollib.util.ValidationException;

public class ToolLibraryMain {

    private static ToolLibraryService service = new ToolLibraryService();

    public static void main(String[] args) {

        System.out.println("--- Neighborhood Tool Library Console ---");

        try {
            Member m = new Member();
            m.setMemberID("MB2030");
            m.setMemberName("Meenakshi Rao");
            m.setFlatOrHouseNo("C-404");
            m.setBlockOrTower("Block-C");
            m.setContactNumber("9998887771");
            m.setEmail("meenakshi.rao@example.com");
            m.setMaxConcurrentLoans(5);
            m.setSecurityDepositAmount(1000.0);
            m.setOutstandingFineAmount(0.0);
            m.setMembershipStatus("ACTIVE");
            m.setJoinedDate(new java.sql.Date(System.currentTimeMillis()));

            boolean ok = service.registerNewMember(m);
            if (ok) {
                System.out.println("MEMBER REGISTERED");
            } else {
                System.out.println("MEMBER ALREADY EXISTS");
            }

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("System Error");
        }

        try {
            java.sql.Date today = new java.sql.Date(System.currentTimeMillis());
            java.sql.Date dueDate = new java.sql.Date(
                    System.currentTimeMillis() + (2L * 24 * 60 * 60 * 1000));

            boolean ok = service.issueToolLoan("MB2030","Electric Drill Kit","POWER_TOOL",today,dueDate,50.0,20.0,"First-time borrower",500);

            if (ok) {
                System.out.println("LOAN ISSUED");
            } else {
                System.out.println("LOAN NOT ISSUED");
            }

        } catch (ValidationException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("System Error");
        }
    }
}
