package Method_Overloading;

public class Pclass
{
    public void m (int a , int b)
    {
        this.m(a); // method with 1 para same call
        System.out.println("====m(a,b)====");
        System.out.println("The value b:"+b);
    }
    public void m(int a)
    {
        System.out.println("====m(a)===");
    }
}
