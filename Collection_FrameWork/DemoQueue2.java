package Collection_FrameWork;
import java.util.*;
public class DemoQueue2
{
    public static void main(String[] args) {
        ArrayDeque<Integer> ad = new ArrayDeque<Integer>();
        for(int i=11;i<=15;i++)
        {
            ad.add((i));
        } // end of loop
        ad.addFirst(600);
        ad.addLast(500);
        System.out.println(ad.toString());
        ad.removeFirst();
        ad.removeLast();
        System.out.println(ad.toString());
        ad.addLast(11);
        ad.addFirst(14);
        System.out.println(ad.toString());
        ad.removeFirstOccurrence(11);
        System.out.println(ad.toString());
        System.out.println("=====ITERATOR<E> -iterator()=====");
        Iterator<Integer> it1 = ad.iterator();
        it1.forEachRemaining((k) ->
        {
            System.out.println(k+ " ");
        });
        System.out.println("=====ITERATOR<E> -Descending iterator()=====");
        Iterator<Integer> it2 = ad.descendingIterator();
        it2.forEachRemaining((k) ->
        {
            System.out.println(k+ " ");
        });



    }
}
