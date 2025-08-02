package JAVA_LINKEDEN_PRACTICE;
 // Count Occurence of any number present in the array

import java.util.Scanner;

public class countOccurenceDemo
{
    public static void main(String[] args)
    {
        int arr [] = {11,11,111,11,11,11,22,33,44,55,66,77,66,44,38};
        //int a[] = new int[50];
        int n;
        int count =0;
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the number you want to search");
        n = obj.nextInt();
        for(int i=0;i<15;i++)
        {
            if(n==arr[i])
            {
                count++;
            }
//            else {
//                System.out.println("The number entered isn't in the array");
//            }

        }
        System.out.println("Content of the Array");
        for(int i=0;i<15;i++)
        {
            System.out.println(arr[i]+" ");
        }
        System.out.println("Number of occurence of "  + n +  "in the array is = " +count);
    }
}
