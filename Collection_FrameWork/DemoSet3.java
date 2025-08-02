package Collection_FrameWork;
import java.util.Scanner;
import java.util.LinkedHashSet;

public class DemoSet3
{
    public static void main(String[] args) {
        LinkedHashSet<Integer> hs1 = new LinkedHashSet<Integer>();
        for(int i=1;i<=5;i++)
        {
            hs1.add(i);
        } // end of loop
        System.out.println("hs1:" +hs1.toString());
        LinkedHashSet<Integer> hs2 = new LinkedHashSet<Integer>();
        for(int i=11;i<=15;i++)
        {
            hs2.add(i);
        } // end of loop
        System.out.println("hs2:" +hs2.toString());
        System.out.println("==== add All() ====");
        hs1.addAll(hs2);
        System.out.println("hs1:"+hs1.toString());
        System.out.println("hs2:"+hs2.toString());


    }
}
