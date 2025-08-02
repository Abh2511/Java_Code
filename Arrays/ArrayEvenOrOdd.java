package Arrays;
import java.util.*;
public class ArrayEvenOrOdd
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
      //  int arr[] = {2,3,5,6,78,1,2,34,66,77};
        int arr[] = new int [10];
        int odd =0;
        int even = 0;
        System.out.println("Enter the 10 contents of the array");
        for(int i=0 ;i<10;i++)
        {
            arr[i] = obj.nextInt();
        }
        for(int i=0 ; i<10;i++)
        {
            if(arr[i] % 2 ==0)
            {
                even++;
            }
            else {
                odd ++;
            }
        }
        System.out.println("Content of the array");
        for(int i=0;i<10;i++)
        {
            System.out.println(arr[i]+" ");
        }
        System.out.println("Total Even No is = " +even);
        System.out.println("Total Odd No is = " +odd);
    }
}
