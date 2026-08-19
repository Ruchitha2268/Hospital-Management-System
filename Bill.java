public class Bill implements Billable {

    private Patient patient;
    private double consultationFee;
    private double medicineCharges;
    private double roomCharges;

    public Bill(Patient patient,
                double consultationFee,
                double medicineCharges,
                double roomCharges) {

        this.patient = patient;
        this.consultationFee = consultationFee;
        this.medicineCharges = medicineCharges;
        this.roomCharges = roomCharges;
    }

    @Override
    public double calculateBill() {

        return consultationFee
                + medicineCharges
                + roomCharges;
    }

    public void displayBill() {

        System.out.println("\n================================");
        System.out.println("          PATIENT BILL");
        System.out.println("================================");

        System.out.println("Patient Name       : " + patient.getName());
        System.out.println("Consultation Fee   : ₹" + consultationFee);
        System.out.println("Medicine Charges   : ₹" + medicineCharges);
        System.out.println("Room Charges       : ₹" + roomCharges);
        System.out.println("--------------------------------");
        System.out.println("Total Bill         : ₹" + calculateBill());
        System.out.println("================================");
    }
}