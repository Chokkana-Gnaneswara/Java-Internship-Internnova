class Employee_Main_2
{
    public static void main(String[] args)
    {
        Developer d1 = new Developer("Gnaneswara", 101, 45000, "Java");
        Manager m1 = new Manager("Rahul", 102, 65000, 8);

        d1.displayDeveloperDetails();

        m1.displayManagerDetails();
    }
}