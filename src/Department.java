public class Department {
    private String departmentName;
    private Doctor[] doctors;

    public Department(String departmentName, Doctor[] doctors) {
        if (departmentName != null && !departmentName.isBlank()) {
            this.departmentName = departmentName.trim();
        } else {
            this.departmentName = "Not assigned";
        }

        if (doctors != null) {
            this.doctors = doctors.clone();
        } else {
            this.doctors = new Doctor[0];
        }
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayInfo() {
        System.out.println("\n===== DEPARTMENT =====");
        System.out.println("Department: " + departmentName);

        if (doctors.length == 0) {
            System.out.println("No doctors assigned.");
            return;
        }

        for (Doctor doctor : doctors) {
            if (doctor != null) {
                doctor.displayInfo();
            }
        }
    }

    @Override
    public String toString() {
        return "Department: " + departmentName +
                ", Doctors: " + doctors.length;
    }
}
