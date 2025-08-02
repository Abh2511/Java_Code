package Local_Member_Inner_Class;

public interface ITest
{
    public abstract void m1(int x);
    public default void m2(int y)
    {
        System.out.println("====ITest default m2(y)===");
        System.out.println("The value of y:"+y);
    }
}
