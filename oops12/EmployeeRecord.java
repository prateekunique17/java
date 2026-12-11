
import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    double salary;
    boolean isDefault;

    
    public Employee() {
        this.id = 0;
        this.name = "Not Assigned";
        this.department = "Not Assigned";
        this.salary = 0.0;
        this.isDefault = true;
    }

    
    public Employee(String name, double salary) {
        this.id = 0;
        this.name = name;
        this.department = "Not Assigned";
        this.salary = salary;
        this.isDefault = false;
    }

    
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.isDefault = false;
    }
}

public class EmployeeRecord {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Employee 1 (default constructor):");
        Employee employee1 = new Employee();

        System.out.print("Employee 2 Name: ");
        String name2 = sc.next();
        System.out.print("Employee 2 Salary: ");
        double salary2 = sc.nextDouble();
        Employee employee2 = new Employee(name2, salary2);

        System.out.print("Employee 3 ID: ");
        int id3 = sc.nextInt();
        System.out.print("Employee 3 Name: ");
        String name3 = sc.next();
        System.out.print("Employee 3 Department: ");
        String dept3 = sc.next();
        System.out.print("Employee 3 Salary: ");
        double salary3 = sc.nextDouble();
        Employee employee3 = new Employee(id3, name3, dept3, salary3);

        System.out.println();
        System.out.println("Employee 1: Default record created");
        System.out.printf("Employee 2: %s, Rs. %.2f%n", employee2.name, employee2.salary);
        System.out.printf("Employee 3: %d, %s, %s, Rs. %.2f%n",
                employee3.id, employee3.name, employee3.department, employee3.salary);

        sc.close();
    }
}