public class Main {

    public static void main(String[] args) {

        EmployeeI emp = new EmployeeI("John", 101, 25000);
        Manager manager = new Manager("Mark", 201, 50000, 10);

        System.out.println("EMPLOYEE INFORMATION");
        System.out.println(emp);

        System.out.println();

        System.out.println("MANAGER INFORMATION");
        System.out.println(manager);
    }
}