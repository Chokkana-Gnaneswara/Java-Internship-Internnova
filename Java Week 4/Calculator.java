import java.util.Scanner;
import java.util.InputMismatchException;
class Calculator{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        try
        {
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.println("\n----- CALCULATOR -----");

            System.out.println("Addition: " + (num1 + num2));

            System.out.println("Subtraction: " + (num1 - num2));

            System.out.println("Multiplication: " + (num1 * num2));

            try
            {
                if(num2 == 0)
                {
                    throw new ArithmeticException("Cannot divide by zero!");
                }

                System.out.println("Division: " + (num1 / num2));

                System.out.println("Modulus: " + (num1 % num2));
            }
            catch(ArithmeticException e)
            {
                System.out.println("Arithmetic Error: " + e.getMessage());
            }
        }
        catch(InputMismatchException e)
        {
            System.out.println("Invalid Input! Please enter numbers only.");
        }
        finally
        {
            System.out.println("\nCalculator execution completed.");
            sc.close();
        }
    
}
}