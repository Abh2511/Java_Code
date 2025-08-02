interface Subtsraction
{
    int sub(int a ,int b);


}

class A implements Subtsraction {
    public int sub(int a ,int b) {
        return a-b;
    }
}
public class InterfaceSub
{
    public static void main(String[]args)
    {
        A obj = new A();
        int result = obj.sub(10,5);
        System.out.println("Sub = " +result);
    }

}
