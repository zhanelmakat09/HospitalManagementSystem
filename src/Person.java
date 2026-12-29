public class Person {
    private static int idGenerator = 1;

    protected int id;
    private String name;
    private int age;

    public Person(){
        this.id = idGenerator++;
        this.name ="Unknown";
        this.age= 0;
    }
    public Person(String name, int age) {
        this();
        if (isValidText(name)) {
            this.name = name;
        }
        if (isValidAge(age)) {
            this.age = age;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean setName(String name) {
        if (!isValidText(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    public void displayInfo() {
        System.out.println("[Person #" + id + "] " + name + ", age " + age);
    }

    @Override
    public String toString(){
        return "ID: " + id + " Name: " + name + " age: " + age;
    }

    static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }
}
