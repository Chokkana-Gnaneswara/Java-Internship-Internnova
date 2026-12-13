import java.util.HashSet;
public class Hashsett{
    public static void main(String[] args){

        HashSet<String> courses = new HashSet<>();

        courses.add("Java");
        courses.add("Python");
        courses.add("C");
        courses.add("C++");
        courses.add("JavaScript");
        courses.add("SQL");
        courses.add("HTML");
        courses.add("Java");
        courses.add("Python");

        System.out.println("All Course Names:");
        System.out.println(courses);
        System.out.println("\nAdding Duplicate Courses:");

        boolean result = courses.add("Java");

        if(result)
        {
            System.out.println("Course added successfully.");
        }
        else
        {
            System.out.println("Java already exists. Duplicate not allowed.");
        }
        String searchCourse = "Python";
        if(courses.contains(searchCourse))
        {
            System.out.println("\n" + searchCourse + " course is available.");
        }
        else
        {
            System.out.println("\n" + searchCourse + " course is not available.");
        }
        System.out.println("\nFinal HashSet:");
        System.out.println(courses);
        System.out.println("\nTotal Unique Courses: " + courses.size());
    }
}
