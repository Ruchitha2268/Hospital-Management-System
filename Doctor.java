public class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    public Doctor(int id, String name, int age, String phone,
                  String specialization, double consultationFee) {

        super(id, name, age, phone);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Doctor Details ---");
        System.out.println("ID                 : " + getId());
        System.out.println("Name               : " + getName());
        System.out.println("Age                : " + getAge());
        System.out.println("Phone              : " + getPhone());
        System.out.println("Specialization     : " + specialization);
        System.out.println("Consultation Fee   : ₹" + consultationFee);
    }
}