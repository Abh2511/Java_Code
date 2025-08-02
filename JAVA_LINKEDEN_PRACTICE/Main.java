package JAVA_LINKEDEN_PRACTICE;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        int number = 12345;
        int sumofDigits = calculateSumOfDigits(number);
        System.out.println("Sum of digits of " + number + " is = :"+sumofDigits);
    }
   protected static int calculateSumOfDigits(int number)
    {
        int sum=0;
        while(number>0)
        {
            int digit = number%10; //EXTRACT THE LAST DIGIT
            sum = sum + digit; // ADD the digit to sum
            number = number / 10; // Remove the last digit from number
        }
        return sum;
    }
}
