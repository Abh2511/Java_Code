package STATIC;

public class ADD
{
    static int a =10;
    static int b =20;
    static int sum;
    public static void main(String[] args)
    {
        sum = a + b;
        System.out.println("The value of a is =" +a);
        System.out.println("The value of b is =" +b);
        System.out.println("The add of a and b is " +sum);
    }
    static
    {
        System.out.println("The value of a is "  +a+    "from the static blocks");

    }
}
