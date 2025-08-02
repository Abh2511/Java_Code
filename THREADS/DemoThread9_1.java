package THREADS;
import java.util.*;
public class DemoThread9_1
{
    public static void main(String[] args) {
        Thread t1 = new Thread(() ->
        {
            for(int i=1;i<=5;i++)
            {
                System.out.println("Task-1");
                try
                {
                    Thread.sleep(2000);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            } //  end of loop
            Thread t2 = new Thread(() ->
            {
               for( int i = 1;i<=5;i++)
               {
                   System.out.println("Task-2");
                   try
                   {
                       Thread.sleep(2000);
                   }
                   catch (Exception e)
                   {
                       e.printStackTrace();
                   }
               }

            });


        });
        t1.start();
//        try
//        {
//            t2.star();
//        }
//        catch (Exception e)
//        {
//            System.out.println("Execute t2");
//        }
        try
        {
            t1.join();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }


    }
}
