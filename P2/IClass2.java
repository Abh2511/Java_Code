package P2;

public class IClass2 implements ITest3
{
    public  void m1(int x)
    {
        System.out.println("====ITest1 m1(x)====");
        System.out.println("The value of x:"+x);
    }
    public void m2(int y)
    {
        System.out.println("====ITest m2(y)===");
        System.out.println("The Value y:"+y);
    }
    public void m3(int z)
    {
        System.out.println("====ITest m3(z)===");
        System.out.println("The Value z:"+z);
    }

}
