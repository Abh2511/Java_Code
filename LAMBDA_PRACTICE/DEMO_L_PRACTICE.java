package LAMBDA_PRACTICE;

public class DEMO_L_PRACTICE
{
    public static void main(String args [])
    {
        ADDABLE ob =(a,b) -> a +b;
        ADDABLE ob1 =(a,b) -> a -b;
        ADDABLE ob2 =(a,b) -> a*b;
        ADDABLE ob3 =(a,b) -> a/b;
        System.out.println("SUM:" + ob.add(33,33));
        System.out.println("DIFFERENCE:"+ob1.add(22,44));
        System.out.println("PRODUCT:"+ob2.add(222,555));
        System.out.println("QUOTIENT:" +ob3.add(44,22));
    }
}
