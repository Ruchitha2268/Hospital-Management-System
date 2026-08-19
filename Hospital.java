import java.util.ArrayList;

public class Hospital {

    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

    public Hospital() {

        patients = new ArrayList<>();
        doctors = new ArrayList<>();
        appointments = new ArrayList<>();
    }

    // ---------------- PATIENT ----------------

    public void addPatient(Patient patient) {

        patients.add(patient);

        System.out.println("\nPatient added successfully!");
    }

    public void viewPatients() {

        if (patients.isEmpty()) {
            System.out.println("\nNo patients found.");
            return;
        }

        for (Patient patient : patients) {
            patient.displayDetails();
        }
    }

    public Patient findPatient(int id) throws HospitalException {

        for (Patient patient : patients) {

            if (patient.getId() == id) {
                return patient;
            }
        }

        throw new HospitalException("Patient not found!");
    }

    // ---------------- DOCTOR ----------------

    public void addDoctor(Doctor doctor) {

        doctors.add(doctor);

        System.out.println("\nDoctor added successfully!");
    }

    public void viewDoctors() {

        if (doctors.isEmpty()) {
            System.out.println("\nNo doctors found.");
            return;
        }

        for (Doctor doctor : doctors) {
            doctor.displayDetails();
        }
    }

    public Doctor findDoctor(int id) throws HospitalException {

        for (Doctor doctor : doctors) {

            if (doctor.getId() == id) {
                return doctor;
            }
        }

        throw new HospitalException("Doctor not found!");
    }

    // ---------------- APPOINTMENT ----------------

    public void bookAppointment(Appointment appointment) {

        appointments.add(appointment);

        System.out.println("\nAppointment booked successfully!");
    }

    public void viewAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("\nNo appointments found.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.displayAppointment();
        }
    }
}