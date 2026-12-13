public class Developer extends Employee_2{
    
    String programmingLanguage;

    Developer(String name, int employeeId, double salary, String programmingLanguage)
    {
        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    void displayDeveloperDetails()
    {
        System.out.println("----- Developer Details -----");
        displayDetails();
        System.out.println("Programming Language : " + programmingLanguage);
        System.out.println("--------------------------------");
    }
}
