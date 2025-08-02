package JAVA_LINKEDEN_PRACTICE;
import java.util.Scanner;
public class Palindrome_Number
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a number");
        int number = obj.nextInt();
        if(isPalindrome(number))
        {
            System.out.println("The number is palindrome = "+number);
        }
        else
        {
            System.out.println("The number is not a palindrome = "+number);
        }

    }
    public static boolean isPalindrome(int num)
    {
        int originalNumber = num;
        int reversedNumber = 0;
        while(num!=0)
        {
            int digit = num%10;
            reversedNumber = reversedNumber * 10 + digit;
            num = num/10;
        }
        return originalNumber == reversedNumber;

    }
}
