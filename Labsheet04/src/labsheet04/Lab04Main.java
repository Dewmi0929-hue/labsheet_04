/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsheet04;

/**
 *
 * @author Dewmi Kaweesha
 */
public class Lab04Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         StaffMember.showSystemName();
         UniversityPolicy.showPolicyHeader();
         System.out.println("University: " + UniversityPolicy.UNIVERSITY_NAME);
         System.out.println();

    Lecturer lecturer1 = new Lecturer(
            "Kasun Perera",
            "L001",
            "IT",
            3,
            50000
    );

    Lecturer lecturer2 = new Lecturer(
            "Ama Fernando",
            "L002",
            "Computing",
            2,
            60000
    );

    LabAssistant labAssistant = new LabAssistant(
            "Nadeesha Silva",
            "A001",
            "Computing",
            80,
            1000
    );
    lecturer1.changeDepartment("Engineering");
    System.out.println("Lecturer 1 Details");
    lecturer1.displayLecturerDetails();
    System.out.println("Monthly Payment: " + lecturer1.calculateMonthlyPayment());

    System.out.println();

    System.out.println("Lecturer 2 Details");
    lecturer2.displayLecturerDetails();
    System.out.println("Monthly Payment: " + lecturer2.calculateMonthlyPayment());

    System.out.println();

    System.out.println("Lab Assistant Details");
    labAssistant.displayLabAssistantDetails();
    System.out.println("Monthly Payment: " + labAssistant.calculateMonthlyPayment());

    System.out.println();
    System.out.println("Total Staff Objects: " + StaffMember.getStaffCount());
    
    double totalPayment =
        lecturer1.calculateMonthlyPayment()
      + lecturer2.calculateMonthlyPayment()
      + labAssistant.calculateMonthlyPayment();

System.out.println("Total Monthly Payment: " + totalPayment);
    
    lecturer1.showCommonNotice();
    lecturer2.showCommonNotice();
    labAssistant.showCommonNotice();
    
    }
    
    
}
