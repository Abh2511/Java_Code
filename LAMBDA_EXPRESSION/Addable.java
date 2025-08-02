package LAMBDA_EXPRESSION;

public interface Addable
{
    int add(int a ,int b);
}
class Main
{
    public static void main(String args [])
    {
        Addable sum = (a ,b) -> a + b;
        System.out.println("Sum = " + sum.add(20,33));
    }
}
