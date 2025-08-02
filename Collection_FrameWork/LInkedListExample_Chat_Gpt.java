package Collection_FrameWork;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.LinkedList;
public class LInkedListExample_Chat_Gpt
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        LinkedList<String> fruits = new LinkedList<String>();
        fruits.add("APPLE");
        fruits.add("BANANA");
        fruits.add("MANGO");
        System.out.println("The Elements in  a LinkedList " + fruits);

        // ADD ELEMENTS AT BEGINNING AND END
        fruits.addFirst("CHERRY");
        fruits.addLast("ORANGE");
        System.out.println("UPDATED FRUITS LIST = " + fruits);

        // ACCESS ELEMENTS
        System.out.println("First Fruit = " + fruits.getFirst());
        System.out.println("Last Fruit = " + fruits.getLast());
        System.out.println("Fruit at index 3 :" + fruits.get(3));

        // remove elements
        fruits.removeFirst();
        fruits.remove("BANANA");
        System.out.println("After Removal = "+ fruits);

        // Replace Element
        fruits.set(1,"GRAPES");
        System.out.println("AFTER REPLACING INDEX 1:" + fruits);

         // SORTING IN ASCENDING ORDER
        Collections.sort(fruits);
        System.out.println("THE FRUITS IN ASCENDING ORDER " + fruits);

        // SORTING IN REVERSE ORDER
        Collections.sort(fruits , Collections.reverseOrder());
        System.out.println("The Fruits in DESCENDING ORDER " + fruits);
    }
}
