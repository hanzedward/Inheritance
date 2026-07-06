public class Manager extends EmployeeI {

    private final int size;

    public Manager(String name, int id, double salary, int size) {
        super(name, id, salary);
        this.size = size;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nSize: " + size;
    }
}