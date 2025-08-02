package LAMBDA_EXPRESSION;

public class DemoLambdaExpression

{
    public static int p=200;
    public static void main(String args [])
    {
        int q=300;
        //Lambda Expression
        ITest ob =(int x) ->
        {
            System.out.println("====m1(x)====");
            System.out.println("The Value x:"+x);
            System.out.println("The Value k:"+ITest.k);
            System.out.println("The Value p:"+p);
            System.out.println("The Value q:"+q);
        };
        ob.m1(123);
        ob.m2(222);
    }


}
