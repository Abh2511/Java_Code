package Collection_FrameWork;
import java.sql.SQLOutput;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class DemoList2
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        ArrayList<Integer> a1  = new ArrayList<>();
        System.out.println("Enter the number of Integer");
        int n = obj.nextInt();
        System.out.println("Enter "+n+" elements ==");
        for(int i=1; i<=n;i++)
        {
            a1.add((obj.nextInt()));
        } // end of loop
        System.out.println("=====SORTING====");
        System.out.println(a1.toString());
        System.out.println("====Sorting Order====");
        System.out.println("\t1.Ascending Order"
            +"]n\t2.Descending Order");
        System.out.println("Enter the Choice");
        switch(obj.nextInt())
        {
            case 1:
                Collections.sort(a1); // DIRECT METHOD FOR THE ASCENDING ORDER.
                System.out.println(a1.toString());
                break;
            case 2:
                Collections.sort(a1); // SORTING ORDER
                for(int i = a1.size() -1;i>=0;i--)
                {
                    System.out.print(a1.get(i) + " ");
                }

                break;
            default:
                System.out.println("Invaid Choice...");

        } // end of switch



    }
}
