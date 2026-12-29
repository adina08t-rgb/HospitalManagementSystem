public class Appointment {
    private Patient patient;
    private Doctor doctor;

    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor,
                       String date, String time, String room) {

        this.patient = patient;
        this.doctor = doctor;

        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayInfo() {

        System.out.println("\n===== APPOINTMENT =====");

        System.out.println("Patient:");

        if (patient != null) {
            patient.displayInfo();
        } else {
            System.out.println("No patient assigned.");
        }

        System.out.println("\nDoctor:");

        if (doctor != null) {
            doctor.displayInfo();
        } else {
            System.out.println("No doctor assigned.");
        }

        System.out.println("\nAppointment details:");
        System.out.println(details);
    }

    @Override
    public String toString() {

        return "Appointment{" +
                "Patient ID=" +
                (patient != null ? patient.getId() : "None") +
                ", Doctor ID=" +
                (doctor != null ? doctor.getId() : "None") +
                ", Details=" + details +
                '}';
    }
}
