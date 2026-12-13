
class StringBuilderr{
    public static void main(String[] args){
        StringBuilder str = new StringBuilder("Hello Java");
        System.out.println("Original String: " + str);
        str.append(" Programming");
        System.out.println("After Append: " + str);
        str.insert(10, " Language");
        System.out.println("After Insert: " + str);
        str.replace(0, 5, "Welcome");
        System.out.println("After Replace: " + str);
        str.reverse();
        System.out.println("After Reverse: " + str);
    }
}
