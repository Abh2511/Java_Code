package Arrays;
import java.util.*;
public class Demo
{
    public static void main(String args [])
    {
        Spliterator<String> sp = Arrays.spliterator(args);
        sp.forEachRemaining((K) ->
        {
            System.out.println(K.toString());
        });
    }

}
