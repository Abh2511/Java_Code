package INTERFACE;

public class IClass  implements ITest {
    public void m1(int x)
    {
       System.out.println("===m1(x)===");
       System.out.println("The Value of x:"+x);
    }
    public void m3(int z)
    {
        System.out.println("===Default Concrete Method m3 ===");
        System.out.println("The Value of z:"+z);
    }
}
