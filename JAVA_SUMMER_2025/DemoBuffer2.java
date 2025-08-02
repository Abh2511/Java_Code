package JAVA_SUMMER_2025;

public class DemoBuffer2
{
    public static void main(String args[])
    {
        StringBuffer sb = new StringBuffer(4); //CONSTRUCTOR CALL;
        System.out.println("default capacity:"+sb.capacity());
        System.out.println("length."+sb.length());
        sb.append("JAVA");
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());
        sb.append("N");
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());

    }
}
