/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labsheet04;

/**
 *
 * @author Dewmi Kaweesha
 */
public class LabAssistant extends StaffMember {

    private int hoursWorked;
    private double hourlyRate;

    // Constructor
    public LabAssistant(String fullName, String staffId, String department,
                        int hoursWorked, double hourlyRate) {
        super(fullName, staffId, department);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Implement abstract method
    @Override
    public double calculateMonthlyPayment() {
        return hoursWorked * hourlyRate;
    }
    // Display method
    public void displayLabAssistantDetails() {
        displayBasicDetails();
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
    }
    
}
