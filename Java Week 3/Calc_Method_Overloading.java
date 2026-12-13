public class Calc_Method_Overloading {
    public static void main(String[] args)
    {
        Calculator c = new Calculator();

        System.out.println("Sum of two integers : " + c.calculate(10, 20));
        System.out.println("Sum of two doubles  : " + c.calculate(10.5, 20.5));
        System.out.println("Sum of three integers: " + c.calculate(10, 20, 30));
    }
}
