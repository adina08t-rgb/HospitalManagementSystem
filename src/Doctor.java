public class Doctor extends Person {

    private String specialization;
    private double salary;

    public Doctor() {
        super();

        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age,
                  String specialization, double salary) {

        super(name, age);

        this.specialization = isValidText(specialization)
                ? specialization.trim() : "Not assigned";

        this.salary = isValidMoney(salary) ? salary : 0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (isValidText(specialization)) {
            this.specialization = specialization.trim();
        }
    }

    public void setSalary(double salary) {
        if (isValidMoney(salary)) {
            this.salary = salary;
        }
    }

    @Override
    public void displayInfo() {

        System.out.println("----- DOCTOR -----");

        super.displayInfo();

        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {

        return "Doctor{" +
                "ID=" + getId() +
                ", Name='" + getName() + '\'' +
                ", Age=" + getAge() +
                ", Specialization='" + specialization + '\'' +
                ", Salary=" + salary +
                '}';
    }
}

