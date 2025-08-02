package Collection_FrameWork;

public class DemoGeneric
{
    public static void main(String args [])
    {
        Display<Integer> ob1 = new Display<Integer>(12);
        System.out.println("Value in ob1 = " +ob1.getRef());
        Display<String> ob2 = new Display<String>("NIT");
        System.out.println("Value in ob2 = " +ob2.getRef());

    }
}
