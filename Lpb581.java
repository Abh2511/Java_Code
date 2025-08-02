// Check if all the values are True
// Write a function that returns true if all parameters are truthy,and false otherwise
import java.util.Scanner;
public class Lpb581
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int i;
        int a[] = new int [n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        boolean flag =true;
        for(i=0;i<n;i++)
        {
            if(a[i]==0)
            {
                flag = false;
                break;
            }
        }
        System.out.print(flag);
    }
}
