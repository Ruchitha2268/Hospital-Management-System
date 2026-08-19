public class Receptionist extends Person {

    private String shift;

    public Receptionist(int id, String name, int age,
                        String phone, String shift) {

        super(id, name, age, phone);
        this.shift = shift;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Receptionist Details ---");
        System.out.println("ID     : " + getId());
        System.out.println("Name   : " + getName());
        System.out.println("Age    : " + getAge());
        System.out.println("Phone  : " + getPhone());
        System.out.println("Shift  : " + shift);
    }
}