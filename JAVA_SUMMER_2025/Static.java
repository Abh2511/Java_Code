package JAVA_SUMMER_2025;
class BTest1
{
    static int k=100;
    static
    {
        System.out.println("===SubClass Static block===");
        System.out.println("The value k:"+k);
    }
}
public class Static
{
    static int z=200;
    public static void main(String args[])
    {
        BTest1.k=200;
        System.out.println("===Main()===");
        System.out.println("The value z = "+z);
        System.out.println("BTest1 Value k = "+BTest1.k);

    }

}
