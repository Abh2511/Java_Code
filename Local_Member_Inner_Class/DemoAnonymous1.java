package Local_Member_Inner_Class;

public class DemoAnonymous1
{
    public static void main(String args [])
    {
        // Anonymous InnerClass as Class Extension.
        PClass ob = new PClass()
        {
            public void dis1(int a)
            {
                System.out.println("====CClass dis1(a)===");
                System.out.println("The value of a :"+a);
            }
            public void dis3( int c)
            {
                System.out.println("====CClass dis3(c)===");
                System.out.println("The value of c :"+c);

            }
        };
        ob.dis1(12);
        ob.dis2(23);
        // ob.dis3(344);
    }
}
