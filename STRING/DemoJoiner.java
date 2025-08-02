package STRING;
import java.util.*;
public class DemoJoiner
{
    public static void main(String args[])
    {
        StringJoiner sj1 = new StringJoiner("+");
        sj1.setEmptyValue("No data available StringJoiner...");
        System.out.println("===Empty StringJoiner===");
        System.out.println(sj1.toString());
        sj1.add("12");
        sj1.add("AUGAST");
        sj1.add("2023");
        System.out.println("===Data From String JOINER===");
        StringJoiner sj2 = new StringJoiner("@");
        sj2.add("SRN");
        sj2.add("HYD");
        sj2.add("61234450");
        System.out.println("===Data From String JOINER 2===");
        System.out.println(sj2.toString());
        sj1.merge(sj2);
        System.out.println("====After merge operation ===");
        System.out.println(sj1.toString());
        System.out.println("====Length()===");
        System.out.println("length:"+sj1.length());

    }
}
