package JAVA_SUMMER_2025;

public class DemoBuffer3
{
    public static void main(String args[])
    {
        StringBuffer sb = new StringBuffer("NITHYD");
        System.out.println("sb:"+sb.toString());
        System.out.println("default capacity = "+sb.capacity());
        System.out.println("length"+sb.toString());
        sb.append("JAVALANGUAGEPROGRAMMING");
        System.out.println("sb:"+sb.toString());
        System.out.println("default capacity = "+sb.capacity());
        System.out.println("length="+sb.toString());

    }
}
