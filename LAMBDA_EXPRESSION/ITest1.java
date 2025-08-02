package LAMBDA_EXPRESSION;

public interface ITest1
{
    public abstract void dis1(int x);
    public default void dis2(int y)
    {
       System.out.println("default dis(y)===");
       System.out.println("The value of y:"+y);

    }

}
