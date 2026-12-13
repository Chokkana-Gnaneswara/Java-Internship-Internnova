public class Employee_2 {

    String name;
    int employeeId;
    double salary;

    Employee_2(String name, int employeeId, double salary)
    {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails()
    {
        System.out.println("Employee Name : " + name);
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Salary        : Rs. " + salary);
    }
   
}
