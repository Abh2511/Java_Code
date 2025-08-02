package Local_Member_Inner_Class;

public class DemoAnonymous2
{
    public static void main(String args [])
    {
        ITest ob = new ITest() {
            public void m1(int x) {
                System.out.println("===m1(x)===");
                System.out.println("The Value of x:" + x);
            }

            public void m3(int z) {
                System.out.println("===m3(z)===");
                System.out.println("The Value of z:" + z);


            }
        };
        ob.m1(23);
        ob.m2(26);
        // ob.m3(21);
    }
}
