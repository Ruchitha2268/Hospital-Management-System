public class Appointment {

    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date;
    private String time;

    public Appointment(int appointmentId, Patient patient,
                       Doctor doctor, String date, String time) {

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void displayAppointment() {

        System.out.println("\n--- Appointment ---");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient        : " + patient.getName());
        System.out.println("Doctor         : " + doctor.getName());
        System.out.println("Specialization : " + doctor.getSpecialization());
        System.out.println("Date           : " + date);
        System.out.println("Time           : " + time);
    }
}