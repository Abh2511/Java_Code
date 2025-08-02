package Arrays;
import java.util.*;
public class ArraySearchDemo
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        int arr [] = { 10,23,21,233,222,112,344,3432};
        int n;
        boolean found = false;
        System.out.println("Enter the number you want to search");
        n = obj.nextInt();
        for(int i=0;i<8;i++)
        {
            if(n==arr[i])
            {
                found = true;
                break;
            }
        }
        if(found)
        {
            System.out.println("Yes Number is present in the array");
        }
        else {
            System.out.println("The Fucking Number isn't present in the array");

        }
   }
}
