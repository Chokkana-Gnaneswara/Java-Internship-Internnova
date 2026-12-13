import java.util.Scanner;

public class Typecasting2 {
    static void main(){
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer value: ");
        int num1 = sc.nextInt();
        System.out.print("Enter a float value: ");
        float num2 = sc.nextFloat();
        System.out.print("Enter a double value: ");
        double num3 = sc.nextDouble();
        System.out.println("\n===== Original Values =====");
        System.out.println("Integer value: " + num1);
        System.out.println("Float value  : " + num2);
        System.out.println("Double value : " + num3);

        // Implicit Type Casting
        double a = num1;
        double b = num2;

        System.out.println("\n===== Implicit Type Casting =====");
        System.out.println("Integer before casting: " + num1);
        System.out.println("Integer after casting to double: " + a);

        System.out.println("Float before casting: " + num2);
        System.out.println("Float after casting to double: " + b);

        // Explicit Type Casting
        int x = (int) num2;
        float y = (float) num3;

        System.out.println("\n===== Explicit Type Casting =====");
        System.out.println("Float before casting: " + num2);
        System.out.println("Float after casting to int: " + x);

        System.out.println("Double before casting: " + num3);
        System.out.println("Double after casting to float: " + y);

        sc.close();
    }    
}
