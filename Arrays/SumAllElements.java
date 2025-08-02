package Arrays;
import java.util.Scanner;
public class SumAllElements
{
    public static void main(String[] args) {
        {
            Scanner obj = new Scanner(System.in);
            int arr[] = new int[34];
            int i;
            int sum=0;
            System.out.println("Enter the elements in array");
            for(i=1;i<10;i++)
            {
                arr[i] = obj.nextInt();
                sum = sum + arr[i];
            }
            System.out.println("The sum of all elements of the array is " +sum);
        }
    }
}
