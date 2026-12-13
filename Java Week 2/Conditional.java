import java.util.Scanner;

 class conditional {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter marks in Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks in Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks in Subject 3: ");
        int m3 = sc.nextInt();

        int total = m1 + m2 + m3;
        double percentage = (total / 300.0) * 100;

        String result;

        if (m1 >= 35 && m2 >= 35 && m3 >= 35) {
            result = "Pass";
        } else {
            result = "Fail";
        }

        System.out.println("\n----- Student Result -----");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks: " + total + "/300");
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Result: " + result);

        sc.close();
    }
}