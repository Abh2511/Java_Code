package POLYMORPHISM;

public class PTest
{
    private int x = 100;
    private PTest()
    {

    }
    public static PTest ob = new PTest();
    private void m1()
    {
        System.out.println("====Private m1()====");
        System.out.println("The value of x:"+x);
    }
    public void access() // NonPrivate Method
    {
        System.out.println("====access()=====");
        System.out.println("The value of x:"+x);
        this.m1();
    }
}
