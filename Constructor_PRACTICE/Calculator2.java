package Constructor_PRACTICE;

import java.util.Scanner;

public class Calculator2
{
    int a, b;

    Calculator2(int x, int y)
    {
        this.a = x;
        this.b = y;
    }
    int add ()
    {
        return a+b;
    }
    int sub()
    {
        return a-b;
    }
    int div()
    {
        return a/b;
    }
    int mul()
    {
        return a*b;
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter first Number");
        int num1 = obj.nextInt();
        System.out.println("Enter the Second Number");
        int num2 = obj.nextInt();
        Calculator2 ob = new Calculator2(num1 ,num2 );
        System.out.println("Addition: " + ob.add());
        System.out.println("Subtraction: " + ob.sub());
        System.out.println("Multiplication: " + ob.mul());
        System.out.println("Division: " + ob.div());

    }
}