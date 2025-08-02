// Create a function that takes a string and returns true or false, depending on whether
// the characters are in order or not.


import java.util.Arrays;
import java.util.Scanner;
public class Lpb353
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s1 = obj.nextLine();
        char ch [] = s1.toCharArray();
        Arrays.sort(ch);
        String s2= new String((ch));
        System.out.println(s1.equals(s2));

    }
}
