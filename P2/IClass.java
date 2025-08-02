package P2;

public class IClass extends PClass implements ITest
{
    public void m2(int y)
    {
        System.out.println("====m2(y)====");
        System.out.println("The Value of y:"+y);
    }
}
