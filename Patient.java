public class Patient extends Person {

    private String disease;
    private String bloodGroup;

    public Patient(int id, String name, int age, String phone,
                   String disease, String bloodGroup) {

        super(id, name, age, phone);
        this.disease = disease;
        this.bloodGroup = bloodGroup;
    }

    public String getDisease() {
        return disease;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Patient Details ---");
        System.out.println("ID          : " + getId());
        System.out.println("Name        : " + getName());
        System.out.println("Age         : " + getAge());
        System.out.println("Phone       : " + getPhone());
        System.out.println("Disease     : " + disease);
        System.out.println("Blood Group : " + bloodGroup);
    }
}