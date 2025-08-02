package Constructor_PRACTICE;

import java.util.Scanner;

public class Calculator
{
    Calculator()
    {}
        int add ( int a, int b)
        {
            return a + b;
        }
        int sub ( int a, int b)
        {
            return a - b;
        }
        int div ( int a, int b)
        {
            return a / b;
        }
        int mul ( int a, int b)
        {
            return a * b;
        }

    public static void main(String[] args)
    {
        Calculator ob = new Calculator();
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a first number");
        int a = obj.nextInt();
        System.out.println("Enter a Second number");
        int b = obj.nextInt();
        System.out.println("The Sum is = " +ob.add(a,b));
        System.out.println("The Diff is = " +ob.sub(a,b));
        System.out.println("The Product is = " +ob.mul(a,b));
        System.out.println("The Remainder is = " +ob.div(a,b));



    }

}