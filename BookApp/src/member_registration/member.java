/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package member_registration;

/**
 *
 * @author Dewmi Kaweesha
 */
public class member {
    

    private final String memberName;
    private final String membershipType;
    private final boolean newsletterSelected;
    private final int numberOfMonths;

    public member(String memberName,
                  String membershipType,
                  boolean newsletterSelected,
                  int numberOfMonths) {

        this.memberName = memberName;
        this.membershipType = membershipType;
        this.newsletterSelected = newsletterSelected;
        this.numberOfMonths = numberOfMonths;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public boolean isNewsletterSelected() {
        return newsletterSelected;
    }

    public int getNumberOfMonths() {
        return numberOfMonths;
    }

    public double getMonthlyFee() {
        if (membershipType.equals("Premium")) {
            return 2500;
        }
        return 1000;
    }

    public double getMembershipFee() {
        double total = getMonthlyFee() * numberOfMonths;

        if (newsletterSelected) {
            total += 200;
        }

        return total;
    }

    public String getNewsletterText() {
        if (newsletterSelected) {
            return "Yes";
        }
        return "No";
    }
}

