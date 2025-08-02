package LAMBDA_EXPRESSION;

public interface ITest
{
    public static final int k =200;
    public abstract void m1(int x);
    public default void m2(int y)
    {
        System.out.println("====Default m2(y)====");
        System.out.println("The Value of y:"+y);
        System.out.println("The Value of k:"+k);
    }
}
