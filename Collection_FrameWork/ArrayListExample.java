package Collection_FrameWork;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListExample
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        // Add Elements
        names.add("ABHIRAT");
        names.add("BOB");
        names.add("HARRY");
        names.add("PRINCE");
        names.add("CHARLIE");

        for(String name : names)
        {
            System.out.println(names);
        }
         //System.out.println("Enter a name you want to insert");
        //String a = obj.nextLine();
        names.add(1, "EXIT");

        // Get Element
        System.out.println("Element at index 2 = " + names.get(2));
        names.set(0,"Alex");

        // Remobe by index and Object
        names.remove(2);  // Remove by index
        names.remove("HARRy"); //  Remove BY VALUE

        // Check size and if empty
        System.out.println("Size:" + names.size());
        System.out.println("Is Empty" + names.isEmpty());

        // Contains
        System.out.println("Contains BOB  = " + names.contains("BOB"));

        // Index Methods
        System.out.println("Index of ABHIRAT " + names.indexOf("ABHIRAT"));

    }
}
