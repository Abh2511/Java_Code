package Collection_FrameWork;
import java.util.*;
import java.util.stream.*;
public class DemoStream1
{
    public static void main(String[] args)
    {
        Integer a[] = {11,9,10,13,17,16};
       // System.out.println(a[0]);
        Stream<Integer> sm = Arrays.stream(a);
        sm.filter((x) ->x<10);

    }
}
