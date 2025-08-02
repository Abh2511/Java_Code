package Collection_FrameWork;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;
public class DemoList1
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        ArrayList<Integer>a1 = new ArrayList<Integer>();
        while(true)
        {
            System.out.println("=== CHOICE===");
            System.out.println("t1.add(E)"
             +"\n\t2.add(int,E)"
             +"\n\t3.remove(Object)"
             +"\n\t4.remove(int)"
             +"\n\t6.set(int,E)"
             +"\n\t7.Display"
             +"\n\t8.exit");
            System.out.println("Enter the choice:");
            switch(obj.nextInt())
            {
                case 1:
                    System.out.println("Enter the Integer - Element");
                    a1.add(obj.nextInt());
                    System.out.println("Element added Successfully");
                    System.out.println(a1.toString());
                    break;
                case 2:
                    if(a1.isEmpty())
                    {
                        System.out.println("List is empty...");

                    }else{
                        System.out.println("Enter the Index");
                        int i1 =obj.nextInt();
                        if(i1>=0 && i1<a1.size())
                        {
                            System.out.println("Enter the element");
                            a1.add(i1,(obj.nextInt()));
                            System.out.println(a1.toString());
                        }else {
                            System.out.println("Invalid Index" );
                        }
                    }
                    break;
                case 3:
                    if(a1.isEmpty())
                    {
                        System.out.println("List is Empty");

                    }
                    else {
                        System.out.println("Enter the element to be removed");
                        Integer ele = (obj.nextInt());
                        if(a1.remove(ele))
                        {
                            System.out.println("Element is removed");
                            System.out.println(a1.toString());
                        }
                        else {
                            System.out.println("Element not available");
                        }
                    }
                    break;
                case 4:
                    if(a1.isEmpty())
                    {
                        System.out.println("List is Empty");
                    }
                    else {
                        System.out.println("Enter the index to remove");
                        int i2 =obj.nextInt();
                        if(i2>=0 && i2<a1.size())
                        {
                            System.out.println("Element removed");
                            Integer el = a1.remove(i2);
                            System.out.println("el" +el);
                            System.out.println(a1.toString());
                        }
                        else {
                            System.out.println("Invalid Index");
                        }
                    }
                    break;
                case 5:
                    if(a1.isEmpty()) {
                        System.out.println("List is Empty");
                    }
                    else
                    {
                        System.out.println("Enter the index to get the ele");
                        int i3 = obj.nextInt();
                        if(i3>0 && i3<a1.size())
                        {
                            Integer el2  = a1.get(i3);
                            System.out.println("Ele at index" +i3+ "is" +el2);
                            System.out.println(a1.toString());
                        }
                        else
                        {
                            System.out.println("Invalid Index Value");
                        }
                    }
                    break;
                case 6:
                    if(a1.isEmpty())
                    {
                        System.out.println("List is empty");
                    }
                    else {
                        System.out.println("Enter the Index");
                        int i4 = obj.nextInt();
                        if(i4>=0 && i4<a1.size())
                        {
                            System.out.println("Enter the element");
                            a1.set(i4,(obj.nextInt()));
                            System.out.println("Element Changed Successfully");
                            System.out.println(a1.toString());
                        }
                        else
                        {
                            System.out.println("Invalid Index");
                        }
                    }
                    break;
                case 7:
                    if(a1.isEmpty())
                    {
                        System.out.println("List is Empty");
                    }
                    else {
                        System.out.println("===ListIterator<E>===");
                        ListIterator<Integer> i1 = a1.listIterator();
                        System.out.println("Forward");
                        while(i1.hasNext())
                        {
                            System.out.println(i1.next() + " ");
                        } // end of loop
                        while(i1.hasPrevious())
                        {
                            System.out.println(i1.previous()+ "");
                        } // end of loop
                    }
                    break;
                case 8:
                    System.out.println("Operations Stopped on List");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");

            }
        }

    }
}
