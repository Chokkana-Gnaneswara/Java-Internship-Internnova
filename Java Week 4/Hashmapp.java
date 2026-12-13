import java.util.HashMap;
import java.util.Map;
class Hashmapp{
        public static void main(String[] args){
        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Gnaneswara");
        students.put(102, "Rahul");
        students.put(103, "Kiran");
        students.put(104, "Priya");
        students.put(105, "Sneha");
        System.out.println("All Student Records:");

        for(Map.Entry<Integer, String> entry : students.entrySet())
        {
            System.out.println("ID: " + entry.getKey()
                    + " Name: " + entry.getValue());
        }
        int searchId = 103;
        if(students.containsKey(searchId))
        {
            System.out.println("\nStudent Found:");
            System.out.println("Student ID: " + searchId);
            System.out.println("Student Name: " + students.get(searchId));
        }
        else
        {
            System.out.println("\nStudent ID " + searchId + " not found.");
        }
        students.remove(102);
        System.out.println("\nAfter Removing Student ID 102:");
        for(Map.Entry<Integer, String> entry : students.entrySet())
        {
            System.out.println("ID: " + entry.getKey()
                    + " Name: " + entry.getValue());
        }
        System.out.println("\nFinal Student Records:");
        System.out.println(students);
    }
}
