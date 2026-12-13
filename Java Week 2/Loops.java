public class Loops {
    static void main(){


        int sum = 0;

        System.out.println("Numbers from 1 to 100:");
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nEven numbers from 1 to 100:");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println("\n\nOdd numbers from 1 to 100:");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }

        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }

        System.out.println("Sum of numbers from 1 to 100: " + sum);
    }
}
