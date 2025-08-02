// Sum of adjacent Distances
// Write a program to calculate and return sum of distances between the adjacent numbers in an array 0f+ve integers.
// input ----> size and array elements
// con ---> no
// output ----> an int value


import java.util.Scanner;
public class Lpb56
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int i , sum=0;
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        for(i=0;i<n-1;i++)
        {
            sum=sum+Math.abs(a[i]-a[i+1]);
        }
        System.out.println(sum);

    }
}
