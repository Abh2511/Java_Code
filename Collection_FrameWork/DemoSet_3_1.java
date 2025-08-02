package Collection_FrameWork;
import java.util.Scanner;
import java.util.LinkedHashSet;
public class DemoSet_3_1
{
    public static void main(String[] args)
    {
        LinkedHashSet<Integer> hs1 = new LinkedHashSet<Integer>();
        for(int i=1;i<=5;i++)
        {
            hs1.add(i);
        }//end of loop
        System.out.println("hs1 : "+hs1.toString());
        LinkedHashSet<Integer> hs2 = new LinkedHashSet<Integer>();
        for(int i=11;i<=15;i++) {
            hs2.add(i);
        }//end of loop
        System.out.println("hs2 : "+hs2.toString());
        System.out.println("****addAll()****");
        hs1.addAll(hs2);
        System.out.println("hs1 : "+hs1.toString());
        System.out.println("hs2 : "+hs2.toString());
        LinkedHashSet<Integer> hs3 = new LinkedHashSet( );
        //Immutable Set Object
        System.out.println("hs3 : "+hs3.toString());
        System.out.println("****containsAll()****");
        boolean k = hs1.containsAll(hs3);
        if(k) {
            System.out.println("Available...");
        }else {
            System.out.println("Not Available...");
        }
        System.out.println("****contains()****");
        boolean z = hs1.contains(100);
        if(z)
        {
            System.out.println("Available...");
        }else
        {
            System.out.println("Not Available...");
        }
        System.out.println("****removeAll()*****");
        hs1.removeAll(hs2);
        System.out.println("hs1 : "+hs1.toString());
        System.out.println("hs2 : "+hs2.toString());
        System.out.println("hs3 : "+hs3.toString());
        System.out.println("*****retainAll()****");
        LinkedHashSet<Integer> hs4 = new LinkedHashSet<Integer>();
        //Immutable Object
        hs1.retainAll(hs4);
        System.out.println("hs1 : "+hs1.toString());
        System.out.println("hs2 : "+hs2.toString());
        System.out.println("hs3 : "+hs3.toString());
        System.out.println("hs4 : "+hs4.toString());
        System.out.println("****size()*****");
        System.out.println("size of hs1:"+hs1.size());
        System.out.println("size of hs2:"+hs2.size());
        System.out.println("size of hs3:"+hs3.size());
        System.out.println("size of hs4:"+hs4.size());
        System.out.println("*****clear()*****");
        hs1.clear();
        //hs3.clear();
        System.out.println("size of hs1:"+hs1.size());
        System.out.println("size of hs2:"+hs2.size());
        System.out.println("size of hs3:"+hs3.size());
        System.out.println("size of hs4:"+hs4.size());

    }
}
