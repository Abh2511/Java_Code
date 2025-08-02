package LAMBDA_EXPRESSION;

public class Display
{
    public Display( int x)
    {
        System.out.println("===Constructor Body===");
        System.out.println("The value of x:"+x);
    }
    public void m1(int y)
    {
        System.out.println("====INSTANCE METHOD BODY====");
        System.out.println("The value of y:"+y);

    }
    public static void m2(int z)
    {
        System.out.println("====INSTANCE METHOD BODY====");
        System.out.println("The value of z:"+z);

    }
}
