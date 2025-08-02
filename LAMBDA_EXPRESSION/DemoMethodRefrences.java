package LAMBDA_EXPRESSION;

public class DemoMethodRefrences
{
    public static void main(String args [])
    {
        System.out.println("====Reference to Constructor====");
        ITest1 ob1 = Display :: new;
        ob1.dis1(12); // Constructor_Body_is_executed
        ob1.dis2(13);
        System.out.println("====Reference to Instance Method ====");
        Display d = new Display(23); //Constructor_Call
        ITest1 ob2 =d :: m1;
        ob2.dis1(144); // Instance_Method_Body_is executed.


    }
}
