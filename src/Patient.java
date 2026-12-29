public class Patient extends Person implements Billable {

    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();

        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age,
                   String diagnosis, double outstandingBalance) {

        super(name, age);

        this.diagnosis = isValidText(diagnosis)
                ? diagnosis.trim() : "Not assigned";

        this.outstandingBalance = isValidMoney(outstandingBalance)
                ? outstandingBalance : 0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis.trim();
        }
    }

    @Override
    public boolean addCharge(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double newBalance = outstandingBalance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (amount > outstandingBalance) {
            return false;
        }

        outstandingBalance -= amount;
        return true;
    }

    public String getPatientRecordLabel() {
        return "Patient record #" + id;
    }

    @Override
    public void displayInfo() {

        System.out.println("----- PATIENT -----");
        super.displayInfo();

        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Outstanding balance: " +
                outstandingBalance);
    }

    @Override
    public String toString() {

        return "Patient{" +
                "ID=" + getId() +
                ", Name='" + getName() + '\'' +
                ", Age=" + getAge() +
                ", Diagnosis='" + diagnosis + '\'' +
                ", Balance=" + outstandingBalance +
                '}';
    }
}
