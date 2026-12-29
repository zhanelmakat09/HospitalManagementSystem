public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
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

    public void displayInfo() {
        System.out.println("Appointment: " + details);
        if (patient != null) {
            patient.displayInfo();
        }
        if (doctor != null) {
            doctor.displayInfo();
        }
    }

    @Override
    public String toString() {
        return "Appointment: " + details + " | Patient: " + patient + " | Doctor: " + doctor;
    }
}
