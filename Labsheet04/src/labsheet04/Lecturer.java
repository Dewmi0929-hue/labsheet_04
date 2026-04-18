/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labsheet04;

/**
 *
 * @author Dewmi Kaweesha
 */
public class Lecturer extends StaffMember {
    private int courseCount;
    private double paymentPerCourse;

    // Constructor
    public Lecturer(String fullName, String staffId, String department,
                     int courseCount, double paymentPerCourse) {
        super(fullName, staffId, department);
        this.courseCount = courseCount;
        this.paymentPerCourse = paymentPerCourse;
    }

    // Implement abstract method
    @Override
    public double calculateMonthlyPayment() {
        return courseCount * paymentPerCourse;
    }

    // Display method
    public void displayLecturerDetails() {
        displayBasicDetails(); // from parent
        System.out.println("Course Count: " + courseCount);
        System.out.println("Payment Per Course: " + paymentPerCourse);
    }
}
