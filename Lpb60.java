// Array pallindronm
// Implement a program to check the array is pallindrom or not.
// input ---->Array size of array
// con----> No
// Output ---> True or False.
import java.util.Scanner;
public class Lpb60
{
    public static void main(String args []) {
        Scanner obj = new Scanner(System.in);
        int i,n,low,high;
        boolean flag=true;
        n=obj.nextInt();
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        low=0;
        high = n-1;
        while(low<=high)
        {
            if(a[low]!=a[high])
            {
                flag=false;
                break;
            }
            low++;
            high--;
        }
        System.out.println(flag);
    }
}
