//package Collection_FrameWork;
//import java.sql.SQLOutput;
//import java.util.*;
//public class DemoSet1
//{
//    public static void main(String args [])
//    {
//        Scanner obj = new Scanner(System.in);
//        Set<Integer> ob =null;
//        String nm = null;
//        while(true)
//        {
//            System.out.println("===CHOICE===");
//            System.out.println("\t1.HashSet<E>"
//                    + "\n\t2.LinkedHashSet<E>"
//                    + "\n\t4.exit");
//            System.out.println("Enter the Choice");
//            switch(obj.nextInt())
//            {
//                case 1:
//                    ob = new HashSet<Integer>();
//                    nm  ="HashSet<E>";
//                    break;
//                case 2:
//                    ob = new LinkedHashSet<Integer>();
//                    nm = "LinkedHashSet<E>";
//                    break;
//                case 3:
//                    ob = new TreeSet<Integer>();
//                    nm = "TreeSet<E>";
//                    break;
//                case 4:
//                    //break;
//                    System.out.println("Operations Stopped on Set<E>");
//                    System.exit(0);
//                default:
//                    System.out.println("Invalid Choice");
//                    continue;
//            } // END OF SWITCH
//            System.out.println(" === PERFORM OPERATIONS ON  "+nm+".....");
//            xyz:
//            while(true)
//            {
//                System.out.println("====Choice===");
//                System.out.println("n1.add(E)"
//                        +"\n\t2.remove(object)"
//                        +"\n\t3.Display Elements"
//                        + "\n\t4.exit");
//                System.out.println("Enter the Choice");
//                switch(obj.nextInt())
//                {
//                    case 1:
//                        System.out.println("Enter the element+);
//                         ob.add(new Integer(obj.nextInt()));
//                        break;
//                    case 2:
//                        break;
//                    case 3:
//                        break;
//                    case 4:
//                        System.out.println("Operation Stopped on" +nm);
//                        break xyz;
//                    default:
//                        System.out.println("Invalid CHoice ");
//                }
//            }
//            }
//
//    }
//}
