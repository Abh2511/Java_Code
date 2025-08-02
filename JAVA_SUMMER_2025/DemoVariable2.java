package JAVA_SUMMER_2025;
class BTest2
{
    int a=20;
    {
        System.out.println("===SubClass Instance block===");
        System.out.println("The Value of a = "+a);
    }
}
public class DemoVariable2
{
    static int z=200;
    public static void main(String args [])
    {
        System.out.println("Object -1");
        BTest2 ob1 = new BTest2();
        System.out.println("=====main()====");
        BTest2 ob2 = new BTest2();
        System.out.println("The value of z="+z);
        //  System.out.println("The value of a="+a);
    }

}
