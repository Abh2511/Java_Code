import java.util.Scanner;
public class Lpb58
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int a [] = new int[n];
        int i;
        boolean flag = true;
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        for(i=0;i<n-1;i++)
        {
            if(a[i]>0 && a[i+1]>0)
            {
                flag = false;
                break;
            }
            if(a[i]>0 && a[i+1]>0)
            {
                flag= false;
                break;
            }
        }
        System.out.println(flag);


    }

}
