package Collection_FrameWork;
import java.util.*;
public class TreeMapExample
{
    public static void main(String[] args)
    {
//        TreeMap<Integer ,String > map = new TreeMap<>();
//        map.put(3,"BANANA");
//        map.put(1,"APPLE");
//        map.put(2,"MANGO");
//        System.out.println("TreeMap(SORTED by keys):"+map);

         LinkedHashMap<Integer ,String> map = new LinkedHashMap<>();
         map.put(10,"DAOG");
         map.put(4,"CAT");
         map.put(15,"ELEPHANT");
         map.put(12,"TIGER");
         map.put(31,"LION");
        System.out.println("LinkedHashMap(insertion order):" +map.toString());


    }
}
