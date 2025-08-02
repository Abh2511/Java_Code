//Sales Report

//a company has a sales record of N products for M days. The company wishes to know the maximum revenue received from a given product of the N products each day. Write an algorithm to find
//the higest revenue received each day.

// input ----> Space seperate M and N
// Con ----> No
//output -----> M space seperated integers representing the maximum in each day.
import java.util.Scanner;
public class Lbp_60
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n,m,i,j ,max;
        n = obj.nextInt();
        m = obj.nextInt();
        int a[][] = new int[n][m];
        for(i=0;i<n;i++)
        {
            for(j=0;j<n;j++)
            {
                a[i][j] = obj.nextInt();
            }
        }
        for(i=0;i<n;i++)
        {
            max=a[i][0];
            for(j=i+1;j<m;j++)
            {
                if(max<a[i][j])
                    max=a[i][j];
            }
            System.out.print(max+" ");
        }

    }

}
