/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labsheet04;

/**
 *
 * @author Dewmi Kaweesha
 */
public abstract class StaffMember {
     private String fullName;
    private final String staffId;
    protected String department;
    
    private static int staffCount =0;

    // Constructor
    public StaffMember(String fullName, String staffId, String department) {
        this.fullName = fullName;
        this.staffId = staffId;
        this.department = department;
        staffCount++;
    }

    // Getters
    public String getFullName() {
        return fullName;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getDepartment() {
        return department;
    }

    // Final method
    public final void displayBasicDetails() {
        System.out.println("Name: " + fullName);
        System.out.println("Staff ID: " + staffId);
        System.out.println("Department: " + department);
    }

    // Abstract method
    public abstract double calculateMonthlyPayment();
    
    public static void showSystemName() {
        System.out.println("=== Campus Staff Payment System ===");
    }

    public static int getStaffCount() {
        return staffCount;
    }
    
    // change department in a controlled way
    public void changeDepartment(String newDepartment) {
    if (newDepartment != null && !newDepartment.isEmpty()) {
        this.department = newDepartment;
    }
   }

    // common notice for all staff
    public final void showCommonNotice() {
    System.out.println("Notice: Follow university policies strictly.");
   }

}
