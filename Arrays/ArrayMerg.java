package Arrays;
import java.util.*;
public class ArrayMerg
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        int i;
        int arr1[] = {1,23,33,44,55,66,77,22,11,49};
        int arr2[] = {2,4,5,6,2};
        System.out.println("Elements of arr");
        for(i=0;i<10;i++)
        {
            System.out.println(arr1 +" ");
        }
        System.out.println("Elements of arr2");
        for(i=0;i<5;i++)
        {
            System.out.println(arr2+" ");
        }
        //arr_merge(arr1 ,arr2);
        System.out.println("Elements of array in merge"+arr1);
    }
}
