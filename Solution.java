import java.util.Scanner;
import java.util.Arrays;
public class Solution
{
        public static void main(String[] args)
        {
            Scanner obj = new Scanner(System.in);
            int n = obj.nextInt();
            int a[] = new int[n];
            int i;
            for(i=0;i<n;i++)
                a[i] = obj.nextInt();
            Arrays.sort(a);
            for(i=0;i<n;i++)
            {
                if(a[i]>=0)
                {
                    System.out.println(a[i]+a[i+1]);
                }
            }

        }
    }
