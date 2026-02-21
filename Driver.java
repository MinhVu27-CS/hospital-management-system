import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        Login login = new Login("patient.csv", "medicalStaff.csv");
        PatientManager manager = login.start(scnr);

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n--- Patient Management System ---");
            System.out.println("1. View logged-in user profile");
            System.out.println("2. View current viewed patient");
            System.out.println("3. Look up a patient (Medical Staff only)");
            System.out.println("4. Edit current viewed patient");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = scnr.nextInt();
            scnr.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    manager.viewLoggedInUser();
                    break;

                case 2:
                    manager.viewCurrentViewedPatient();
                    break;

                case 3:
                    manager.lookupPatient(scnr);
                    break;

                case 4:
                    manager.editCurrentViewedPatient(scnr);
                    break;

                case 5:
                    manager.generateReport(scnr);
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scnr.close();
    }
}