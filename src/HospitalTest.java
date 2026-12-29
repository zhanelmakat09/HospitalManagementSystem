public class HospitalTest {
    public static void main(String[] args) {
        Patient patient = new Patient("Aruzhan", 20, "Flu", 5000);
        Doctor doctor = new Doctor("Marat", 52, "Cardiologist", 600000);
        check("IDs are unique across subclasses", patient.getId() != doctor.getId());

        Doctor invalid = new Doctor(" ", 150, null, -1);
        check("invalid constructor input uses defaults",
                invalid.getName().equals("Unknown") && invalid.getAge() == 0
                        && invalid.getSpecialization().equals("Not assigned") && invalid.getSalary() == 0);

        check("invalid setters keep old values",
                !doctor.setName("") && !doctor.setAge(121) && !doctor.setSalary(Double.NaN)
                        && doctor.getName().equals("Marat") && doctor.getAge() == 52
                        && doctor.getSalary() == 600000);

        check("charge 2000 to 5000 = 7000",
                patient.addCharge(2000) && patient.getOutstandingBalance() == 7000);
        check("pay 3000 from 7000 = 4000",
                patient.payBill(3000) && patient.getOutstandingBalance() == 4000);
        check("pay 5000 from 4000 is rejected",
                !patient.payBill(5000) && patient.getOutstandingBalance() == 4000);

        check("zero, negative and nonfinite amounts are rejected",
                !patient.addCharge(0) && !patient.addCharge(-1)
                        && !patient.addCharge(Double.NaN) && !patient.addCharge(Double.POSITIVE_INFINITY)
                        && !patient.payBill(0) && !patient.payBill(-1)
                        && !patient.payBill(Double.NaN) && !patient.payBill(Double.POSITIVE_INFINITY)
                        && patient.getOutstandingBalance() == 4000);

        Patient rich = new Patient("Test", 30, "Test", Double.MAX_VALUE);
        check("charge cannot make balance infinite",
                !rich.addCharge(Double.MAX_VALUE) && rich.getOutstandingBalance() == Double.MAX_VALUE);

        Appointment appointment = new Appointment(patient, doctor, "2027-01-11", "09:00", "101");
        doctor.setSpecialization("Surgeon");
        check("appointment shows updated specialization", appointment.toString().contains("Surgeon"));
        check("appointment shows its own details", appointment.toString().contains("Room: 101"));
    }

    private static void check(String testName, boolean passed) {
        System.out.println((passed ? "PASS: " : "FAIL: ") + testName);
    }
}

