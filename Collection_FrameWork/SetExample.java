package Collection_FrameWork;
import java.util.*;
public class SetExample
{
    public static void main(String[] args)
    {
        Set<String> set = new HashSet<>();
        // 1.add() - Add elements to the set
        set.add("APPLE");
        set.add("BANANA");
        set.add("CHERRY");
        set.add("APPLE"); // DUPLICATE ELEMENT WON'T BE ADDEd

        System.out.println("ELEMENTS OF SETS :" +set);
        // 2.size() - GET NUMBER OF ELEMENTS
        System.out.println("SIZE OF SET:" +set.size());

        // 3.contains() - check if an element exists
        System.out.println("Contains = " + set.contains("BANANA"));

        // 4.remove() - Check if an element exists
        set.remove("BANANA");
        System.out.println("After Removing BANANA:" +set);

        // 5. isEmpty() – Check if set is empty
        System.out.println("Is set empty? " + set.isEmpty());

        // 6. iterator() – Iterate through the set
        System.out.print("Iterating using iterator: ");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 7. for-each loop – Another way to iterate
        System.out.print("Iterating using for-each: ");
        for (String item : set) {
            System.out.print(item + " ");
        }
        System.out.println();

        // 8. clear() – Remove all elements
        set.clear();
        System.out.println("Set after clear(): " + set);
    }
}
