public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = "Not assigned";
        this.salary = 0;
        if (isValidText(specialization)) {
            this.specialization = specialization;
        }
        if (isValidSalary(salary)) {
            this.salary = salary;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Doctor #" + id + "] " + getName() + ", age " + getAge()
                + ", specialization: " + specialization + ", salary: " + salary);
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Salary: " + salary;
    }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }
}