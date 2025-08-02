package WrapperClass;

import java.util.ArrayList;
public class WrapperExample
{
    public static void main(String[] args)
    {
        int num = 10;

        Integer obj = Integer.valueOf(num);

        int newNum = obj.intValue(); // int newNum = obj ;

        ArrayList<Integer> list = new ArrayList<>();
        list.add(num) ;  // Autoboxing
        list.add(20);
        list.add(30);
        System.out.println("Wrapper Object" +obj);
        System.out.println("Primitive from Wrapper " +newNum);
        System.out.println("ArrayList Elements " +list);
    }
}
