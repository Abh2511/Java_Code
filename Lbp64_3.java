import java.util.Arrays;
import java.util.Scanner;
public class Lbp64_3
//{
//    public static void main(String [] args)
//    {
//        Scanner obj = new Scanner(System.in);
//        int n = obj.nextInt(),i;
//        int a [] = new int[n];
//        for(i=0;i<n;i++)
//            a[i]= obj.nextInt();
//        Arrays.sort(a);
//        for(i=0;i<n/2;i++)
//            System.out.println(a[i]+" ");
//        for(i=n-1;i>n/2;i--)
//            System.out.print(a[i]+" ");
//
//    }
//
//}
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        System.out.println(s.charAt(s.length() -1)+" b "+s.charAt(s.length()-2));
    }
}