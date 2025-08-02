package PRACTICE_ASIGNMENT;
import java.util.Scanner;
public class Program_3
{

    public static int getLeast(int num1 , int num2) {
        if (num1 < 0 || num2 < 0) {
            return -1;
        }
        if (num1 == 0 || num2 == 0) {
            return -2;
        } else {
            return (num1 < num2) ? num1 : num2;
        }
    }
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a first number =");
        int num1 = obj .nextInt();
        System.out.println("Enter a Second number =");
        int num2 = obj .nextInt();

        int Show = getLeast(num1 ,num2);
        System.out.println("Final = " +Show);
    }
}
