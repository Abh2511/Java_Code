package STRING_JUNE;

public class DemoString1
{
    public static void main(String args [])
    {
        System.out.println("=====String Literal Process ======");
        String s1 = "OOP";
        System.out.println("s1:"+s1);
        System.out.println("char from index - 0:" +s1.charAt(0));
        System.out.println("char from index - 1:" +s1.charAt(1));
        System.out.println("char from index - 2:" +s1.charAt(2));
        System.out.println("====new Operator Process ====");
        String s2 =  new String("AADFg"); // CONSTRUCTOR_CALL
        System.out.println("char from index - 0:" +s2.charAt(0));
        System.out.println("char from index - 1:" +s2.charAt(1));
        System.out.println("char from index - 2:" +s2.charAt(2));



    }
}
