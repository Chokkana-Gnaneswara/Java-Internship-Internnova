public class Manager extends Employee_2
{
    int teamSize;

    Manager(String name, int employeeId, double salary, int teamSize)
    {
        super(name, employeeId, salary);
        this.teamSize = teamSize;
    }

    void displayManagerDetails()
    {
        System.out.println("----- Manager Details -----");
        displayDetails();
        System.out.println("Team Size     : " + teamSize);
        System.out.println("--------------------------------");
    }
} 
