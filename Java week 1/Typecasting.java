class Typecasting{
    public static void main(){
// Implicit Type Casting
        int a = 100;
        double b = a;

        System.out.println("Implicit Type Casting:");
        System.out.println("Before Casting (int): " + a);
        System.out.println("After Casting (double): " + b);

        // Explicit Type Casting
        double x = 25.75;
        int y = (int) x;

        System.out.println("\nExplicit Type Casting:");
        System.out.println("Before Casting (double): " + x);
        System.out.println("After Casting (int): " + y);
            /*

            Implicit Type Casting is automatically performed by Java.
            It converts a smaller data type into a larger compatible data type.
        
            Explicit Type Casting is manually performed by the programmer.
            It converts a larger data type into a smaller data type using the casting operator.
            During explicit casting, some data may be lost.
            */

    }

}