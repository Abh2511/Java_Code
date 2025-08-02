package SET;
import java.util.*;
public class LinkedHashSetExample
{
    public static void main(String[] args)
    {
        int n;
        Scanner obj = new Scanner(System.in);
        Set<String> animals  = new LinkedHashSet<>();
        animals.add("DOG");
        animals.add("CAT");
        animals.add("SNAKE");
        animals.add("BIRDS");
        animals.add("LION");
        animals.add("CAT");
        System.out.println("ANIMALS = " +animals);
        // for each loop
       // for(String animal : animals)
         //   System.out.println(animal);
        for(int i=0;i< animals.size();i++)
        {
            System.out.println(animals);
        }




    }
}
