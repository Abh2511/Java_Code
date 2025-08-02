package THREADS;
import test.*;
import java.util.*;

public class DemoThread2
{
    public static void main(String[] args)
    {
        Selection ob = new Selection();
        // User - 1 Thread
        Thread t1 = new Thread(() ->
        {
            synchronized(ob)
            {
                ob.select(1, "Alex");
            }

        });
        // User -2 Thread
        Thread t2 = new Thread(() ->
        {
            synchronized(ob)
            {
                ob.select(1, "Ram");
            }
        });
        t1.start();
        t2.start();

    }
}
