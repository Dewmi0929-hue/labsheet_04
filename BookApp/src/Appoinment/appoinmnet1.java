/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Appoinment;

/**
 *
 * @author Dewmi Kaweesha
 */
public class appoinmnet1 {
    
    private final String patientName;
    private final String appointmentType;
    private final String patientCategory;
    private final double baseFee;

    public appoinmnet1(String patientName, String appointmentType,
                       String patientCategory, double baseFee) {

        this.patientName = patientName;
        this.appointmentType = appointmentType;
        this.patientCategory = patientCategory;
        this.baseFee = baseFee;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public String getPatientCategory() {
        return patientCategory;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public double calculateFinalFee() {

        double fee = baseFee;

        if (appointmentType.equals("Specialist")) {
            fee += 1500;
        } else if (appointmentType.equals("Online")) {
            fee -= 500;
        }

        if (patientCategory.equals("Child")) {
            fee -= 300;
        } else if (patientCategory.equals("Senior")) {
            fee -= 500;
        }

        return fee;
    }

    public String getAppointmentMessage() {
        return appointmentType + " appointment selected";
    }
}

