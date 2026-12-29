public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis;
        }
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        // id is protected, so it is used directly; name and age are private, so getters are used
        System.out.println("[Patient #" + id + "] " + getName() + ", age " + getAge()
                + ", diagnosis: " + diagnosis + ", balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return super.toString() + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
}