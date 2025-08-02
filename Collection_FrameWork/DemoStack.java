package Collection_FrameWork;
import java.util.*;
import java.util.Scanner;
public class DemoStack
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        Stack<Integer> ob = new Stack<Integer>();
        while(true)
        {
            System.out.println("====CHOICE===");
            System.out.println("\t1.push(E)"
              +"\n\t2.pop()"
              +"\n\t3.peek()"
                    +"\n\t3.pop()"
                    +"\n\t4.search(Object)"
                    +"\n\t5.Exit");
            System.out.println("Enter the Choice");
            switch(obj.nextInt())
             {
                case 1:
                    System.out.println("Enter the Element");
                    ob.push(obj.nextInt());
                    System.out.println(ob. toString());
                    break;
                case 2:
                    if(ob.empty())
                    {
                        System.out.println("Stack is empty ...");
                    }
                    else {
                        ob.pop();
                        System.out.println("Element is Deleted");
                        System.out.println(ob.toString());
                    }
                    break;
                case 3:
                    if(ob.empty())
                    {
                        System.out.println("Stack is empty");
                    }
                    else {
                        System.out.println("Peek element:" +ob.peek());
                        System.out.println(ob.toString());
                    }
                    break;
                case 4:
                    if(ob.empty())
                    {
                        System.out.println("Stack is empty ....");
                    }
                    else
                    {
                        System.out.println("Enter the ele to be searched:");
                        Integer e1 = (obj.nextInt());
                        int pos = ob.search(e1);
                        if(pos>0)
                        {
                            System.out.println("Element found at position = " +pos);
                        }
                        else
                        {
                            System.out.println("Element not found in that position =" +pos);
                        }
                    }
                    break;
                case 5:
                    System.out.println("Operations stopped on Stack<E>");
                    break;
            }
        }// end of loop

    }
}
