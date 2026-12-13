class Employee_Main{
        public static void main(String[] args)
    {
        Employee e1 = new Employee();

        Employee e2 = new Employee(102, "Rahul", "HR", 30000);
        Employee e3 = new Employee(103, "Priya", "Finance", 35000);

        System.out.println("Employee 1 (Default Constructor)");
        e1.displayDetails();

        System.out.println("Employee 2 (Parameterized Constructor)");
        e2.displayDetails();

        System.out.println("Employee 3 (Parameterized Constructor)");
        e3.displayDetails();
    }
}
