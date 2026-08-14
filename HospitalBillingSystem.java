import java.util.Scanner;

class Patient {
    String patientName;
    double consultationFee;

    // Parameterized constructor
    Patient(String patientName, double consultationFee) {
        this.patientName = patientName;
        this.consultationFee = consultationFee;
    }

    // Method with arguments to calculate final consultation amount
    double calculateFinalAmount(double fee) {
        double discount;

        if (fee >= 2000) {
            discount = fee * 0.10;
        } else {
            discount = fee * 0.05;
        }

        return fee - discount;
    }

    // Method to calculate discount
    double calculateDiscount(double fee) {
        if (fee >= 2000) {
            return fee * 0.10;
        } else {
            return fee * 0.05;
        }
    }

    // Separate method to display details
    void displayDetails() {
        double discount = calculateDiscount(consultationFee);
        double finalAmount = calculateFinalAmount(consultationFee);

        System.out.println("Patient Name: " + patientName);
        System.out.printf("Original Consultation Fee: Rs.%.2f%n", consultationFee);
        System.out.printf("Discount: Rs.%.2f%n", discount);
        System.out.printf("Final Amount: Rs.%.2f%n", finalAmount);
        System.out.println("-----------------------------------");
    }
}

public class HospitalBillingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array of 5 Patient objects
        Patient[] patients = new Patient[5];

        // Input details using loop
        for (int i = 0; i < 5; i++) {

            System.out.println("\nEnter details of Patient " + (i + 1));

            System.out.print("Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Consultation Fee: ");
            double fee = sc.nextDouble();

            sc.nextLine();

            // Create Patient object
            patients[i] = new Patient(name, fee);
        }

        // Display details of all patients
        System.out.println("\n========== CONSULTATION BILL ==========");

        for (int i = 0; i < 5; i++) {
            patients[i].displayDetails();
        }

        sc.close();
    }
}