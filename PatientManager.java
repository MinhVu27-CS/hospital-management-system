import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;

public class PatientManager {

    private User currentUser;
    private String patientFileName;
    private ArrayList<Patient> allPatients;
    private Patient currentViewedPatient;
    private boolean isPatient;

    public PatientManager(User currentUser, String patientFileName) {
        this.currentUser = currentUser;
        this.patientFileName = patientFileName;
        allPatients = new ArrayList<>();

        try {
            FileInputStream patientFile = new FileInputStream(patientFileName);
            Scanner patFile = new Scanner(patientFile);
            while (patFile.hasNextLine()) {
                String[] p = patFile.nextLine().split(",");
                Patient patient = new Patient(Integer.parseInt(p[0]), p[1], p[2], p[3], p[4], p[5]);
                allPatients.add(patient);
            }
            patFile.close();
        } catch (Exception e) {
            System.out.println("Error loading patient file");
        }

        for (int i = 0; i < allPatients.size() - 1; i++) {
            for (int j = i + 1; j < allPatients.size(); j++) {
                if (allPatients.get(i).getId() > allPatients.get(j).getId()) {
                    Patient temp = allPatients.get(i);
                    allPatients.set(i, allPatients.get(j));
                    allPatients.set(j, temp);
                }
            }
        }

        if (currentUser instanceof Patient) {
            currentViewedPatient = (Patient) currentUser;
        } else {
            currentViewedPatient = null;
        }

        isPatient = currentUser instanceof Patient;
    }

    public void viewLoggedInUser() {
        System.out.println(currentUser);
    }

    public void viewCurrentViewedPatient() {
        if (currentViewedPatient == null) {
            System.out.println("No patient selected.");
        } else {
            System.out.println(currentViewedPatient);
        }
    }

    public void lookupPatient(Scanner scnr) {
        if (isPatient) {
            System.out.println("Patients cannot search other patients.");
            return;
        }

        System.out.println("Enter patient ID to search:");
        int searchID = scnr.nextInt();
        scnr.nextLine();

        int[] ids = new int[allPatients.size()];
        for (int i = 0; i < allPatients.size(); i++) {
            ids[i] = allPatients.get(i).getId();
        }

        int index = binarySearchIndex(ids, searchID);
        if (index == -1) {
            System.out.println("Patient not found.");
        } else {
            currentViewedPatient = allPatients.get(index);
            System.out.println("Patient found!");
            System.out.println(currentViewedPatient);
        }
    }

    private int binarySearchIndex(int[] ids, int target) {
        int low = 0, high = ids.length - 1, mid;

        while (low <= high) {
            mid = (low + high) / 2;

            if (ids[mid] == target) return mid;
            else if (ids[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public void editCurrentViewedPatient(Scanner scnr) {

        if (currentViewedPatient == null) {
            System.out.println("No patient selected.");
            return;
        }

        if (isPatient && currentViewedPatient != currentUser) {
            System.out.println("Patients may only edit their own info.");
            return;
        }

        System.out.println("Which attribute to change?");
        System.out.println("1. Password");
        System.out.println("2. Name");
        System.out.println("3. Email");
        System.out.println("4. Treatment Notes");

        int choice = scnr.nextInt();
        scnr.nextLine();

        switch (choice) {
            case 1:
                System.out.println("Enter new password:");
                currentViewedPatient.setPassword(scnr.nextLine());
                break;

            case 2:
                System.out.println("Enter new name:");
                currentViewedPatient.setName(scnr.nextLine());
                break;

            case 3:
                System.out.println("Enter new email:");
                currentViewedPatient.setEmail(scnr.nextLine());
                break;

            case 4:
                System.out.println("Enter new treatment notes:");
                currentViewedPatient.setTreatment_notes(scnr.nextLine());
                break;

            default:
                System.out.println("Invalid choice.");
                return;
        }

        for (int i = 0; i < allPatients.size(); i++) {
            if (allPatients.get(i).getId() == currentViewedPatient.getId()) {
                allPatients.set(i, currentViewedPatient);
                break;
            }
        }

        try {
            PrintWriter writer = new PrintWriter(new FileOutputStream(patientFileName, false));
            for (Patient p : allPatients) {
                writer.println(p.toString());
            }
            writer.close();
            System.out.println("Changes saved.");
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public void generateReport(Scanner scnr) {
        scnr.nextLine();
        System.out.println("Enter a file name to generate report:");
        String fileName = scnr.nextLine();
        System.out.println("Which report do you want to generate?\n1: List of Patients Sorted by ID\n2: List of Patients Sorted by Name\n3: List of ALL Emails Sorted Alphabetically\n4: Info of Currently Logged-in User");
        int choice = scnr.nextInt();
        try {
            PrintWriter writer = new PrintWriter(new FileOutputStream(fileName));
            switch (choice) {
                case 1:
                    writer.println("Patients Sorted by ID (ID, Name, Email):");

                    for (Patient p : allPatients) {
                        writer.println(p.getId() + "," + p.getName() + "," + p.getEmail());
                    }
                    break;
                case 2:
                    writer.println("Patients Sorted by Name (ID, Name, Email):");

                    ArrayList<Patient> nameSorted = new ArrayList<>(allPatients);

                    for (int i = 0; i < nameSorted.size() - 1; i++) {
                        for (int j = i + 1; j < nameSorted.size(); j++) {
                            if (nameSorted.get(i).getName().compareToIgnoreCase(nameSorted.get(j).getName()) > 0) {
                                Patient temp = nameSorted.get(i);
                                nameSorted.set(i, nameSorted.get(j));
                                nameSorted.set(j, temp);
                            }
                        }
                    }

                    for (Patient p : nameSorted) {
                        writer.println(p.getId() + "," + p.getName() + "," + p.getEmail());
                    }
                    break;
                case 3:
                    writer.println("All Emails Sorted Alphabetically:");

                    ArrayList<String> emails = new ArrayList<>();
                    for (Patient p : allPatients) {
                        emails.add(p.getEmail());
                    }

                    for (int i = 0; i < emails.size() - 1; i++) {
                        for (int j = i + 1; j < emails.size(); j++) {
                            if (emails.get(i).compareToIgnoreCase(emails.get(j)) > 0) {
                                String temp = emails.get(i);
                                emails.set(i, emails.get(j));
                                emails.set(j, temp);
                            }
                        }
                    }

                    for (String email : emails) {
                        writer.println(email);
                    }
                    break;
                case 4:
                    writer.println("Logged-in User Information:");
                    writer.println(currentUser.toString());
                    break;
            }
            writer.close();
            System.out.println("Report successfully generated in file: " + fileName);
        }
        catch (Exception e) {
            System.out.println("Error writing to file.");
        }
    }
}
