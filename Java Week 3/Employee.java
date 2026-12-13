public class Employee {
    int employeeId;
    String employeeName;
    String department;
    double salary;
   Employee()
    {
        employeeId = 101;
        employeeName = "Gnaneswara";
        department = "IT";
        salary = 25000;
    }
    Employee(int id, String name, String dept, double sal)
    {
        employeeId = id;
        employeeName = name;
        department = dept;
        salary = sal;
    }
    void displayDetails()
    {
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);
        System.out.println("Salary        : " + salary);
        System.out.println("--------------------------------");
    }
}

