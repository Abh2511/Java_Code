package Collection_FrameWork;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Vector;
import java.util.Enumeration;
public class DemoVector_DemoList7
{

    public static void main(String[] args)
    {
        Vector<Integer>v = new Vector<Integer>();
        Scanner obj = new Scanner(System.in);
        for(int i=11;i<=15;i++)
        {
            v.addElement(i);
        } // end of loop
        System.out.println(v.toString());
        System.out.println("FirstEle:" +v.firstElement());
        System.out.println("LastEle:" +v.lastElement());
        Enumeration<Integer> e1 = v.elements();
        while(e1.hasMoreElements())
        {
            System.out.println(e1.nextElement() + " ");
        } // end of loop
        System.out.println("===Enumeration<E> - as ITERATOR");
        Enumeration<Integer> e2 = v.elements();
        Iterator<Integer> it = e2.asIterator();
        it.forEachRemaining((k) ->
        {
            System.out.println(k+" ");
        });

    }
}
