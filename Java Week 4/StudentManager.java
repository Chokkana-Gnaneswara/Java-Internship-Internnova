import java.util.ArrayList;
import java.util.HashSet;

public class StudentManager
{
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student)
    {
        for(Student existingStudent : students)
        {
            if(existingStudent.getStudentId() == student.getStudentId())
            {
                System.out.println("This student ID is already registered.");
                return;
            }
        }

        students.add(student);
        System.out.println("Student record added successfully.");
    }

    public void viewStudents()
    {
        if(students.isEmpty())
        {
            System.out.println("There are no student records to display.");
            return;
        }

        System.out.println("\n---------------- Student Records ----------------");
        System.out.printf("%-12s %-20s %-18s %-5s%n",
                "Student ID", "Student Name", "Course", "Age");
        System.out.println("--------------------------------------------------");

        for(Student student : students)
        {
            System.out.printf("%-12d %-20s %-18s %-5d%n",
                    student.getStudentId(),
                    student.getStudentName(),
                    student.getCourse(),
                    student.getAge());
        }

        System.out.println("--------------------------------------------------");
    }

    public void searchStudent(int studentId)
    {
        for(Student student : students)
        {
            if(student.getStudentId() == studentId)
            {
                System.out.println("\nStudent record found.");
                System.out.println("Student ID   : " + student.getStudentId());
                System.out.println("Student Name : " + student.getStudentName());
                System.out.println("Course       : " + student.getCourse());
                System.out.println("Age          : " + student.getAge());
                return;
            }
        }

        System.out.println("No student was found with ID " + studentId + ".");
    }

    public void removeStudent(int studentId)
    {
        for(int i = 0; i < students.size(); i++)
        {
            if(students.get(i).getStudentId() == studentId)
            {
                students.remove(i);
                System.out.println("Student record removed successfully.");
                return;
            }
        }

        System.out.println("No student was found with ID " + studentId + ".");
    }

    public void displayUniqueCourses()
    {
        HashSet<String> courses = new HashSet<>();

        for(Student student : students)
        {
            courses.add(student.getCourse());
        }

        if(courses.isEmpty())
        {
            System.out.println("There are no courses to display.");
            return;
        }

        System.out.println("\nAvailable unique courses:");

        for(String course : courses)
        {
            System.out.println("- " + course);
        }

        System.out.println("Total unique courses: " + courses.size());
    }
}
