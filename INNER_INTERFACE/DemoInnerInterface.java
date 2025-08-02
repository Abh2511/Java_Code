package INNER_INTERFACE;

public class DemoInnerInterface
{
    public static void main(String args [])
    {
        System.out.println("====Display from InnerInterface in  Class=====");
        SubClass.ITest1 ob = (int a) ->
        {
            System.out.println("====dis1(a)===");
            System.out.println("The Value a:"+a);
        };
        SubClass.ITest11 ob11 = (int b) ->
        {
            System.out.println("====m11(b)===");
            System.out.println("The Value b:"+b);

        };
        ob.m1(22);
        ob11.m11(22);
        System.out.println("=====InnerInterface in Interface =====");
        ITest.ITes2 ob2  = (int c) ->
        {
            System.out.println(" ====m2(c)====");
            System.out.println("The value of c:"+c);
        };
        System.out.println("=====InnerInterface in Abstract Class");
        AClass.ITest3 ob3  = (int d) ->
        {
            System.out.println(" ====m3(d)====");
            System.out.println("The value of d:"+d);
        };
        AClass.ITest3 ob4  = (int e) ->
        {
            System.out.println(" ====m33(e)====");
            System.out.println("The value of e:"+e);
        };
        ob3.m3(22);
        ob4.m3(22);


    }

}
