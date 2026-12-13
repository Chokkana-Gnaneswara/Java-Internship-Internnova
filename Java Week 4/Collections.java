import java.util.ArrayList;
public class Collections{
    public static void main(String[] args){
        ArrayList<String> students = new ArrayList<>();
        students.add("Gnaneswara");
        students.add("Rahul");
        students.add("Kiran");
        students.add("Priya");
        students.add("Sneha");
        System.out.println("Student Names:");
        for(String name : students)
        {
            System.out.println(name);
        }
      
        students.remove("Kiran");
        System.out.println("\nAfter Removing Kiran:");
        for(String name : students)
        {
            System.out.println(name);
        }

        String searchName = "Priya";

        if(students.contains(searchName))
        {
            System.out.println("\n" + searchName + " is found in the collection.");
        }
        else
        {
            System.out.println("\n" + searchName + " is not found in the collection.");
        }

        System.out.println("\nFinal Student Collection:");
        System.out.println(students);
    }
}
