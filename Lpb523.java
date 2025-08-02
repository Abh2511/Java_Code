// Calculate the Mean
// Implement a function that takes an array of numbers and returns the mean (average) of all those numbers
// input ===> an array size and elements
// con ====>No
// output .===> print mean value and round to two decimal places

import java.util.Scanner;
public class Lpb523
{
        public static void main(String[] args)
        {
            Scanner obj = new Scanner(System.in);
            int n = obj.nextInt();
            int sum = 0,i;
            int a[] = new int [n];
            for(i=0;i<n;i++)
                a[i] = obj.nextInt();
            for(i=0;i<n;i++)
                sum=sum+a[i];
            System.out.println("%.2f,(double)sum/n");

        }

    }
// Not run