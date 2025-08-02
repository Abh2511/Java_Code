package Collection_FrameWork;
import  java.util.*;

public class DemoMap1
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        Map<String , ProductValues> m = null;
        while(true)
        {
            System.out.println("====Choice===");
            System.out.println(" \t1.HashMap"
                           +"\n\t2.LinkedHashMap"
                           +"\n\t2.TreeMap"
                           +"\n\t2.Hashtable"
                           +"\n\t2.exit");
            System.out.println("Enter the Choice");
            switch(Integer.parseInt(obj.nextLine()))
            {
                case 1:
                    m = new HashMap<String ,ProductValues>();
                    //nm = "HashMap";
                    break;
                case 2:
                    m = new LinkedHashMap<String, ProductValues>();
                    //nm = "LinkedHashMap";
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;

            } // end of switch
        }
    }
}
