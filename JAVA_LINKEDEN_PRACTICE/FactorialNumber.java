package JAVA_LINKEDEN_PRACTICE;

import java.util.Scanner;

public class FactorialNumber
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        int factorial = 1;
        System.out.println("Enter any Number = ");
        int number =6;
        for(int i=1;i<=number;i++)
        {
            factorial = factorial*i;
        }
        System.out.println("Factorial of the number is = " +factorial);

    }
}
