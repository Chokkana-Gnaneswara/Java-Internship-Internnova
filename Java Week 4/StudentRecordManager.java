import java.util.Scanner;

public class StudentRecordManager
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while(true)
        {
            System.out.println("\n===== Student Record Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Display Unique Courses");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;

            try
            {
                choice = Integer.parseInt(sc.nextLine().trim());
            }
            catch(NumberFormatException e)
            {
                System.out.println("Please enter a valid number for your choice.");
                continue;
            }

            switch(choice)
            {
                case 1:
                    try
                    {
                        System.out.print("Enter student ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());

                        if(id <= 0)
                        {
                            System.out.println("Student ID must be a positive number.");
                            break;
                        }

                        System.out.print("Enter student name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Enter course name: ");
                        String course = sc.nextLine().trim();

                        System.out.print("Enter student age: ");
                        int age = Integer.parseInt(sc.nextLine().trim());

                        if(name.isEmpty() || course.isEmpty())
                        {
                            System.out.println("Student name and course cannot be empty.");
                            break;
                        }

                        if(age <= 0)
                        {
                            System.out.println("Age must be a positive number.");
                            break;
                        }

                        Student student = new Student(id, name, course, age);
                        manager.addStudent(student);
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("Please enter numbers for the student ID and age.");
                    }
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    try
                    {
                        System.out.print("Enter student ID to search: ");
                        int id = Integer.parseInt(sc.nextLine().trim());

                        if(id <= 0)
                        {
                            System.out.println("Student ID must be a positive number.");
                            break;
                        }

                        manager.searchStudent(id);
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("Please enter a valid student ID.");
                    }
                    break;

                case 4:
                    try
                    {
                        System.out.print("Enter student ID to remove: ");
                        int id = Integer.parseInt(sc.nextLine().trim());

                        if(id <= 0)
                        {
                            System.out.println("Student ID must be a positive number.");
                            break;
                        }

                        manager.removeStudent(id);
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("Please enter a valid student ID.");
                    }
                    break;

                case 5:
                    manager.displayUniqueCourses();
                    break;

                case 6:
                    System.out.println("Thank you for using the Student Record Manager. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("That option is not available. Please choose from 1 to 6.");
            }
        }
    }
}
