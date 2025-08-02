package SET;
import java.util.*;
public class TreeSetExample
{
    public static void main(String[] args) {
        Set<Integer> numbers = new TreeSet<>();
        numbers.add(30);
        numbers.add(25);
        numbers.add(20);
        numbers.add(10);
        numbers.add(22);
        numbers.add(10);
        numbers.contains(32);
        //System.out.println("ELEMENTS FROM TREE_SET = " +numbers);
        System.out.println("The Size of the set = " +numbers.size());
        System.out.println("The element in the set contains yes / no = " +numbers.contains(32));
        //System.out.println("The element in the set contains NO  = " +numbers.contains(22));
        for(int Integer: numbers);
        {
            System.out.println(numbers);
        }
    }
}
//
