import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Patients: both constructor types
        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Aruzhan Bekova", 20, "Flu", 5000);
        patients[1] = new Patient("Timur Saparov", 45, "Hypertension", 12000);
        patients[2] = new Patient();
        patients[2].setName("Dana Omarova");
        patients[2].setAge(31);
        patients[2].setDiagnosis("Migraine");
        patients[2].addCharge(3000);

        // Doctors: both constructor types
        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("Aliya Nurlanova", 39, "Therapist", 450000);
        doctors[1] = new Doctor("Marat Iskakov", 52, "Cardiologist", 600000);
        doctors[2] = new Doctor();
        doctors[2].setName("Saule Akhmetova");
        doctors[2].setAge(35);
        doctors[2].setSpecialization("Neurologist");
        doctors[2].setSalary(520000);

        // Aggregation: departments receive existing doctors
        Department[] departments = new Department[2];
        departments[0] = new Department("Therapy", new Doctor[]{doctors[0]});
        departments[1] = new Department("Heart and Brain", new Doctor[]{doctors[1], doctors[2]});

        // Association: appointments receive existing patients and doctors
        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[0], "2027-01-11", "09:00", "101");
        appointments[1] = new Appointment(patients[1], doctors[1], "2027-01-11", "10:30", "205");
        appointments[2] = new Appointment(patients[2], doctors[2], "2027-01-12", "14:00", "210");

        // One array of the superclass type for all people
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};

        System.out.println("===== OVERRIDING: Person[] and displayInfo() =====");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }

        System.out.println();
        System.out.println("===== SHARED REFERENCE =====");
        System.out.println("Before: " + appointments[0].getDoctor());
        doctors[0].setSpecialization("Pulmonologist");
        System.out.println("After:  " + appointments[0].getDoctor());

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // decimal numbers with a dot: 1500.50
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    for (int i = 0; i < patients.length; i++) {
                        patients[i].displayInfo();
                    }
                    break;
                case 2:
                    for (int i = 0; i < doctors.length; i++) {
                        doctors[i].displayInfo();
                    }
                    break;
                case 3:
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;
                case 4:
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;
                case 5:
                    findPerson(scanner, people);
                    break;
                case 6:
                    addCharge(scanner, patients);
                    break;
                case 7:
                    payBill(scanner, patients);
                    break;
                case 8:
                    updateSpecialization(scanner, doctors);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Error: there is no such option.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static void findPerson(Scanner scanner, Person[] people) {
        int id = readInt(scanner, "Enter person ID: ");
        Person person = findById(people, id);
        if (person == null) {
            System.out.println("Error: person not found.");
        } else {
            person.displayInfo();
        }
    }

    private static void addCharge(Scanner scanner, Patient[] patients) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = (Patient) findById(patients, id);
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.println("Success. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: charge rejected. Balance: " + patient.getOutstandingBalance());
        }
    }

    private static void payBill(Scanner scanner, Patient[] patients) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = (Patient) findById(patients, id);
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.println("Success. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: payment rejected. Balance: " + patient.getOutstandingBalance());
        }
    }

    private static void updateSpecialization(Scanner scanner, Doctor[] doctors) {
        int id = readInt(scanner, "Enter doctor ID: ");
        Doctor doctor = (Doctor) findById(doctors, id);
        if (doctor == null) {
            System.out.println("Error: doctor not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        String specialization = scanner.nextLine();
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Success. New specialization: " + doctor.getSpecialization());
        } else {
            System.out.println("Error: specialization cannot be blank.");
        }
    }


    private static Person findById(Person[] people, int id) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].getId() == id) {
                return people[i];
            }
        }
        return null;
    }

    private static int readInt(Scanner scanner, String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Error: enter a whole number: ");
        }
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }

    private static double readDouble(Scanner scanner, String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.print("Error: enter a number: ");
        }
        double number = scanner.nextDouble();
        scanner.nextLine();
        return number;
    }
}
