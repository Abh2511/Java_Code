package Collection_FrameWork;
import java.util.Scanner;
import java.util.PriorityQueue;
public class DemoQue1
{
    public static void main(String[] args)
    {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        for(int i =11;i<=15;i++)
        {
            pq.add((i));
        } // end of loop
        System.out.println("the elements in priority queue is" +pq);
        pq.remove();
        System.out.println(pq.toString());
        System.out.println("Peek ELEMENT " +pq.peek());
        System.out.println(pq.toString());
        System.out.println("poll ele:"+pq.poll());
        System.out.println(pq.toString());
        pq.offer((500));
        System.out.println(pq.toString());
        System.out.println("element " +pq.element());
        System.out.println(pq.toString());
    }
}
