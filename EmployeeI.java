public class EmployeeI {

    private final String name;
    private final int id;
    private final double salary;

    public EmployeeI(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Name: " + name +
               "\nID: " + id +
               "\nSalary: " + salary;
    }
}