package JAVA_LINKEDEN_PRACTICE;

import java.util.Scanner;

public class Swapingoftwonumbers
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the first Number");
        int a = obj.nextInt();
        System.out.println("Enter the second Number");
        int b = obj.nextInt();
        System.out.println("Before Swapping:a ="+a+",b ="+b);
        a = a+b;
        b = a-b;
        a = a-b;
        //System.out.println(("After Swapping:a ="+a+",b = "+b);
    }
}
