public class Department {
    private String name;
    private Doctor[] doctors; // aggregation: doctors are created outside

    public Department(String name, Doctor[] doctors) {
        this.name = "Unknown";
        this.doctors = new Doctor[0];
        if (Person.isValidText(name)) {
            this.name = name;
        }
        if (doctors != null) {
            this.doctors = doctors;
        }
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (!Person.isValidText(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i] != null) {
                doctors[i].displayInfo();
            }
        }
    }

    @Override
    public String toString() {
        return "Department: " + name + ", Doctors: " + doctors.length;
    }
}