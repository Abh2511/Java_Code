package inheritance;

public class PClass
{
    public static int a=10;
    public static void m1()
    {
        System.out.println("===PClass Static m1()===");
        System.out.println("The value a:"+a);
    }
    static
    {
        System.out.println("===PClas Instance block ====");
        System.out.println("The value a:"+a);
    }
}
