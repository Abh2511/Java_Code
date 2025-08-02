package Collection_FrameWork;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.function.Predicate;

public class DemoList6
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        LinkedList<Integer> ob = new LinkedList<Integer>();
        System.out.println("Enter the Number elements to be addes");
        int n = obj.nextInt();
        System.out.println("Enter "+n+"  elements...");
        for(int i=0;i<=n;i++)
        {
            ob.add(obj.nextInt());
        } // END OF LOOP
        System.out.println("====List<E> eles===");
        System.out.println(ob.toString());
        System.out.println("====Prime Numbers ====");
        Predicate<Integer> p  =(k) ->
        {
          boolean z = false;
          int count = 0;
          for(int i=1;i<=k;i++)
          {
              if(n % i ==0)
              {
                  count++;
              }
          } //  end of loop
            if(count ==2)
            {
                z = true;
            }
            return z;
        };
        ob.forEach((z) ->
        {
            if(p.test(z))
            {
                System.out.println(z+" ");
            }
        } );

    }
}
