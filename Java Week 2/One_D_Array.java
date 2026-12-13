import java.util.Scanner;

class One_D_Array{

     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;
        int highest, lowest;

        System.out.println("Enter marks of 5 students:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        highest = marks[0];
        lowest = marks[0];

        for (int i = 0; i < 5; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = total / 5.0;

        System.out.println("----- Student Marks -----");

        System.out.println("Marks of Students:");

        for (int i = 0; i < 5; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    
}
}