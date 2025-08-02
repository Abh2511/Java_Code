package STRING_JUNE;
import java.util.*;
public class StringSum
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        //System.out.println("Enter a String");
        String str = obj.nextLine();
        int sum=0;
        int len = str.length();
        for(int i=0;i<= len-1; i++)
        {
            char ch = str.charAt(i) ; // char by index
            int k = (int)ch; // Convert char into ASCII
            if(k>=48 && k<=57)
            {
                System.out.println(ch+" ");
                String s1 = String.valueOf(ch);
                // Convert CHar to String
                int z = Integer.parseInt(s1);
                //Convert String to Integer
                sum = sum+z;

            }
        } // end of loop
        System.out.println("The length of the string is ="+len);
        System.out.println("SUM OF NUMBERS:"+sum);
    }
}
