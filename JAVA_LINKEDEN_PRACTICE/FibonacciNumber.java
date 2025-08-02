package JAVA_LINKEDEN_PRACTICE;
import java.util.*;
public class FibonacciNumber
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a number for finding the fibonacci series");
        int number = obj.nextInt();
        int first = 0 ,second = 1 ,next;
        System.out.println("Fibonacci Series is  ");
        for(int i=0;i<=number;i++)
        {
            System.out.println(first+" ");
            next = second +first;
            first = second;
            second = next;
        }

    }
}
