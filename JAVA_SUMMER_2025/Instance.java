package JAVA_SUMMER_2025;

public class Instance
{
    int b=23; // local variable memory in method_frame.
    public static void main(String args[])
    {
        int c=30;
        Instance ob = new Instance();
        System.out.println("===main()==");
        System.out.println("The value b="+ob.b);
        System.out.println("The value c="+c);

    }

}
