// Sum of adjacent elements
// implement a program to find sum of adjacent elements in the array
//input ===> an array size and elements
// con ===> no
// o/p ===> array with sum of adjacent elements
import java.util.Scanner;
public class Lpb531 {
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int i,s=0;
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i] = obj.nextInt();
        for(i=0;i<n;i++)
        {
            s=s+a[i];
            System.out.print(s+" ");
        }
    }
}
