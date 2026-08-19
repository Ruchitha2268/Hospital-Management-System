import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Hospital hospital = new Hospital();

    public static void main(String[] args) {

        int choice;

        do {

            displayMainMenu();

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    patientMenu();
                    break;

                case 2:
                    doctorMenu();
                    break;

                case 3:
                    appointmentMenu();
                    break;

                case 4:
                    generateBill();
                    break;

                case 5:
                    searchPatient();
                    break;

                case 6:
                    System.out.println("\nThank you for using Hospital Management System!");
                    break;

                default:
                    System.out.println("\nInvalid choice!");
            }

        } while (choice != 6);

        scanner.close();
    }

    // ---------------- MAIN MENU ----------------

    static void displayMainMenu() {

        System.out.println("\n==========================================");
        System.out.println("       HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        System.out.println("1. Patient Management");
        System.out.println("2. Doctor Management");
        System.out.println("3. Appointment Management");
        System.out.println("4. Generate Bill");
        System.out.println("5. Search Patient");
        System.out.println("6. Exit");

        System.out.print("\nEnter your choice: ");
    }

    // ---------------- PATIENT MENU ----------------

    static void patientMenu() {

        System.out.println("\n--------- PATIENT MANAGEMENT ---------");

        System.out.println("1. Add Patient");
        System.out.println("2. View Patients");

        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                addPatient();
                break;

            case 2:
                hospital.viewPatients();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    static void addPatient() {

        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Disease: ");
        String disease = scanner.nextLine();

        System.out.print("Enter Blood Group: ");
        String bloodGroup = scanner.nextLine();

        Patient patient = new Patient(
                id,
                name,
                age,
                phone,
                disease,
                bloodGroup
        );

        hospital.addPatient(patient);
    }

    // ---------------- DOCTOR MENU ----------------

    static void doctorMenu() {

        System.out.println("\n--------- DOCTOR MANAGEMENT ---------");

        System.out.println("1. Add Doctor");
        System.out.println("2. View Doctors");

        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                addDoctor();
                break;

            case 2:
                hospital.viewDoctors();
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    static void addDoctor() {

        System.out.print("Enter Doctor ID: ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = scanner.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = scanner.nextDouble();

        Doctor doctor = new Doctor(
                id,
                name,
                age,
                phone,
                specialization,
                fee
        );

        hospital.addDoctor(doctor);
    }

    // ---------------- APPOINTMENT ----------------

    static void appointmentMenu() {

        System.out.println("\n--------- APPOINTMENT MANAGEMENT ---------");

        System.out.print("Enter Appointment ID: ");
        int appointmentId = scanner.nextInt();

        System.out.print("Enter Patient ID: ");
        int patientId = scanner.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = scanner.nextInt();

        scanner.nextLine();

        try {

            Patient patient = hospital.findPatient(patientId);

            Doctor doctor = hospital.findDoctor(doctorId);

            System.out.print("Enter Date: ");
            String date = scanner.nextLine();

            System.out.print("Enter Time: ");
            String time = scanner.nextLine();

            Appointment appointment =
                    new Appointment(
                            appointmentId,
                            patient,
                            doctor,
                            date,
                            time
                    );

            hospital.bookAppointment(appointment);

        } catch (HospitalException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }

    // ---------------- BILL ----------------

    static void generateBill() {

        System.out.print("\nEnter Patient ID: ");
        int patientId = scanner.nextInt();

        try {

            Patient patient = hospital.findPatient(patientId);

            System.out.print("Enter Consultation Fee: ");
            double consultationFee = scanner.nextDouble();

            System.out.print("Enter Medicine Charges: ");
            double medicineCharges = scanner.nextDouble();

            System.out.print("Enter Room Charges: ");
            double roomCharges = scanner.nextDouble();

            Bill bill =
                    new Bill(
                            patient,
                            consultationFee,
                            medicineCharges,
                            roomCharges
                    );

            bill.displayBill();

        } catch (HospitalException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }

    // ---------------- SEARCH ----------------

    static void searchPatient() {

        System.out.print("\nEnter Patient ID: ");
        int id = scanner.nextInt();

        try {

            Patient patient = hospital.findPatient(id);

            patient.displayDetails();

        } catch (HospitalException e) {

            System.out.println("\nError: " + e.getMessage());
        }
    }
}