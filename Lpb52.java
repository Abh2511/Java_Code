//Validate ATM PIN
// Implement a program that will test if a string is valid PIN or not via a regular expression.
//Exactly 4 characters
//Input ---> an input from the user
// con--> con
// output ---> True or False

import java.util.Scanner;
public class Lpb52
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        System.out.println(s.matches("[1-9]{4}"));
    }

}
