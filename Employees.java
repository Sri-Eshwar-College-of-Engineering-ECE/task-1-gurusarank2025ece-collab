import java.util.Scanner;
public class Employees {
    String employeeId,name;
    int salary;
    static int employeeCount = 0 ;
    Employees(String employeeId, String name, int salary){
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        employeeCount++;
    }
    void displayEmployee(){
        System.out.println("\nEmployee Details : \n");
        System.out.println("Employee ID : "+ employeeId );
        System.out.println("Employee Name : "+ name );
        System.out.println("Salary : "+  salary );
    }
    static void displayEmployeeCount(){
        System.out.println("Employee Count : "+  employeeCount );
    }
    static String getEmployeeId(){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter employee ID : ");
        return s.nextLine();
    }
    static String getName(){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter employee name : ");
        return s.nextLine();
    }
    static int getSalary(){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Salary : ");
        return s.nextInt();
    }
    public static void main(String[] args) {
        Employees e = new Employees(getEmployeeId(),getName(), getSalary() );
        Employees a = new Employees(getEmployeeId(),getName(),getSalary());
        Employees d = new Employees(getEmployeeId(),getName(),getSalary());
        e.displayEmployee();
        a.displayEmployee();
        d.displayEmployee();
        displayEmployeeCount();
    }
}