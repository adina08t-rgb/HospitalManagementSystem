import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Patient p1 = new Patient();

        p1.setName("Aruzhan Sadykova");
        p1.setAge(25);
        p1.setDiagnosis("Flu");

        Patient p2 = new Patient(
                "Daniyar Karimov",
                34,
                "Hypertension",
                5000
        );

        Patient p3 = new Patient(
                "Amina Nur",
                19,
                "Migraine",
                2500
        );

        Patient[] patients = {p1, p2, p3};

        Doctor d1 = new Doctor();

        d1.setName("Aliya Omarova");
        d1.setAge(40);
        d1.setSpecialization("Therapist");
        d1.setSalary(350000);

        Doctor d2 = new Doctor(
                "Askar Nurlanov",
                45,
                "Cardiologist",
                500000
        );

        Doctor d3 = new Doctor(
                "Madina Serik",
                32,
                "Neurologist",
                400000
        );

        Doctor[] doctors = {d1, d2, d3};


        Department dep1 = new Department(
                "Therapy Department",
                new Doctor[]{d1, d2}
        );

        Department dep2 = new Department(
                "Neurology Department",
                new Doctor[]{d3}
        );

        Department[] departments = {dep1, dep2};



        Appointment a1 = new Appointment(
                p1, d1,
                "30.12.2026",
                "09:00",
                "Room 101"
        );

        Appointment a2 = new Appointment(
                p2, d2,
                "30.12.2026",
                "11:30",
                "Room 205"
        );

        Appointment a3 = new Appointment(
                p3, d3,
                "31.12.2026",
                "14:00",
                "Room 310"
        );

        Appointment[] appointments = {a1, a2, a3};



        Person[] people = {
                p1, p2, p3,
                d1, d2, d3
        };

        System.out.println("===== POLYMORPHISM DEMONSTRATION =====");

        for (Person person : people) {
            person.displayInfo();
            System.out.println();
        }


        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println("   HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Display all patients");
            System.out.println("2. Display all doctors");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find a person by ID");
            System.out.println("6. Add a patient charge");
            System.out.println("7. Pay a patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {

                System.out.println("Error: Please enter a number.");

                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ALL PATIENTS =====");

                    for (Patient patient : patients) {
                        patient.displayInfo();
                    }

                    break;


                case 2:

                    System.out.println("\n===== ALL DOCTORS =====");

                    for (Doctor doctor : doctors) {
                        doctor.displayInfo();
                    }

                    break;


                case 3:

                    for (Department department : departments) {
                        department.displayInfo();
                    }

                    break;


                case 4:

                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                    }

                    break;


                case 5: {

                    System.out.print("Enter person ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.nextLine();
                        break;
                    }

                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Person found = findPerson(
                            searchId, people
                    );

                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Person not found.");
                    }

                    break;
                }


                case 6: {

                    System.out.print("Enter patient ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.nextLine();
                        break;
                    }

                    int patientId = scanner.nextInt();
                    scanner.nextLine();

                    Patient patient = findPatient(
                            patientId, patients
                    );

                    if (patient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }

                    System.out.print("Enter charge amount: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.nextLine();
                        break;
                    }

                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    if (patient.addCharge(amount)) {

                        System.out.println("Charge added successfully.");
                        System.out.println(
                                "New balance: " +
                                        patient.getOutstandingBalance()
                        );

                    } else {
                        System.out.println("Invalid charge amount.");
                    }

                    break;
                }


                case 7: {

                    System.out.print("Enter patient ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.nextLine();
                        break;
                    }

                    int patientId = scanner.nextInt();
                    scanner.nextLine();

                    Patient patient = findPatient(
                            patientId, patients
                    );

                    if (patient == null) {
                        System.out.println("Patient not found.");
                        break;
                    }

                    System.out.print("Enter payment amount: ");

                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.nextLine();
                        break;
                    }

                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    if (patient.payBill(amount)) {

                        System.out.println("Payment successful.");
                        System.out.println(
                                "Remaining balance: " +
                                        patient.getOutstandingBalance()
                        );

                    } else {
                        System.out.println(
                                "Payment rejected. Check the amount and balance."
                        );
                    }

                    break;
                }


                case 8: {

                    System.out.print("Enter doctor ID: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid ID.");
                        scanner.nextLine();
                        break;
                    }

                    int doctorId = scanner.nextInt();
                    scanner.nextLine();

                    Doctor doctor = findDoctor(
                            doctorId, doctors
                    );

                    if (doctor == null) {
                        System.out.println("Doctor not found.");
                        break;
                    }

                    System.out.print("Enter new specialization: ");

                    String specialization = scanner.nextLine();

                    String oldSpecialization =
                            doctor.getSpecialization();

                    doctor.setSpecialization(specialization);

                    if (doctor.getSpecialization().equals(oldSpecialization)
                            && !specialization.equals(oldSpecialization)) {

                        System.out.println(
                                "Invalid specialization. No changes made."
                        );

                    } else {

                        System.out.println(
                                "Specialization updated successfully."
                        );
                    }

                    break;
                }


                case 0:

                    running = false;

                    System.out.println(
                            "Hospital Management System closed."
                    );

                    break;


                default:

                    System.out.println("Invalid menu option.");
            }
        }

        scanner.close();
    }


    private static Person findPerson(
            int id, Person[] people) {

        for (Person person : people) {

            if (person.hasId(id)) {
                return person;
            }
        }

        return null;
    }


    private static Patient findPatient(
            int id, Patient[] patients) {

        for (Patient patient : patients) {

            if (patient.hasId(id)) {
                return patient;
            }
        }

        return null;
    }


    private static Doctor findDoctor(
            int id, Doctor[] doctors) {

        for (Doctor doctor : doctors) {

            if (doctor.hasId(id)) {
                return doctor;
            }
        }

        return null;
    }
}
