import java.util.Scanner;
public class MethodParams_Return {
    int square(int n) {
        return n * n;
    }
    int cube(int n) {
        return n * n * n;
    }

    double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    int maximum(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MethodParams_Return obj = new MethodParams_Return();

        System.out.print("Enter a number to find square: ");
        int n = sc.nextInt();

        System.out.print("Enter a number to find cube: ");
        int c = sc.nextInt();

        System.out.print("Enter three numbers to find average: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int d = sc.nextInt();

        System.out.print("Enter two numbers to find maximum: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println("\n----- Results -----");

        System.out.println("Square: " + obj.square(n));
        System.out.println("Cube: " + obj.cube(c));
        System.out.println("Average: " + obj.average(a, b, d));
        System.out.println("Maximum: " + obj.maximum(x, y));

        sc.close();
    }
}


