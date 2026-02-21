import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileInputStream;

public class Login {
    private String patientFileName;
    private String medicalStaffFileName;
    private User currentUser;

    public Login(String patientFileName, String medicalStaffFileName) {
        this.patientFileName = patientFileName;
        this.medicalStaffFileName = medicalStaffFileName;
        this.currentUser = null;
    }

    public PatientManager start(Scanner scnr){
        System.out.println("Are you logging in as a patient or medical staff?");
        String person = scnr.nextLine().toLowerCase();

        while ((!person.equals("patient")) && (!person.equals("medical staff"))){
            System.out.println("Invalid input! Please choose patient or medical staff");
            person = scnr.nextLine().toLowerCase();
        }

        boolean found = false;

        while (!found) {

            System.out.print("Enter username: ");
            String username = scnr.nextLine();

            System.out.print("Enter password: ");
            String password = scnr.nextLine();

            if (person.equals("patient")) {
                found = tryPatientLogin(username, password);
            } else {
                found = tryMedicalStaffLogin(username, password);
            }

            if (!found) {
                System.out.println("Invalid username or password! Try again.\n");
            }
        }

        System.out.println("\nLogin successful!");

        return new PatientManager(currentUser, patientFileName);
    }

    private boolean tryPatientLogin(String username, String password) {
        try {
            Scanner file = new Scanner(new FileInputStream(patientFileName));

            while (file.hasNextLine()) {
                String[] p = file.nextLine().split(",");

                if (username.equals(p[1]) && password.equals(p[2])) {
                    currentUser = new Patient(
                            Integer.parseInt(p[0]),
                            p[1], p[2], p[3], p[4], p[5]
                    );
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Patient file not found!");
        }
        return false;
    }

    private boolean tryMedicalStaffLogin(String username, String password) {
        try {
            Scanner file = new Scanner(new FileInputStream(medicalStaffFileName));

            while (file.hasNextLine()) {
                String[] m = file.nextLine().split(",");

                if (username.equals(m[1]) && password.equals(m[2])) {
                    currentUser = new MedicalStaff(
                            Integer.parseInt(m[0]),
                            m[1], m[2], m[3], m[4], m[5]
                    );
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Medical staff file not found!");
        }
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}