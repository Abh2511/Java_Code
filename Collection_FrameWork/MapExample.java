package Collection_FrameWork;
import java.util.*;
public class MapExample
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        Map<Integer , String> map = new HashMap<>();
        map.put(1,"APPLE");
        map.put(2,"BANANA");
        map.put(3,"CHERRY");
        map.put(4,"STRAWBERRY");
      //  System.out.println("MAP:" +map);
        for(int i =0 ;i< map.size();i++)
        {
            System.out.println(map);
        }

        // Accessing a value
        System.out.println("Value for key 2:" +map.get(2));
        // Checking if a key exists
        System.out.println("Contains key 3? = " +map.containsKey(3));
        //Checking if a value exists
        System.out.println("Contains value 'BANANA' ?" +map.containsValue("BANANA"));
        // Removing a key value pair
        map.remove(1);
        System.out.println("After removing key 1:" +map);



    }
}
