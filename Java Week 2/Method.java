import java.util.Scanner;

public class Method {

    int add(int a, int b) {
        return a + b;
    }

    int subtract(int a, int b) {
        return a - b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int divide(int a, int b) {
        return a / b;
    }

    int modulus(int a, int b) {
        return a % b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Method obj = new Method();

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.println("\n----- Calculator Results -----");

        System.out.println("Addition: " + obj.add(num1, num2));
        System.out.println("Subtraction: " + obj.subtract(num1, num2));
        System.out.println("Multiplication: " + obj.multiply(num1, num2));

        if (num2 != 0) {
            System.out.println("Division: " + obj.divide(num1, num2));
            System.out.println("Modulus: " + obj.modulus(num1, num2));
        } else {
            System.out.println("Division: Cannot divide by zero");
            System.out.println("Modulus: Cannot perform modulus by zero");
        }

        sc.close();

    }
}
