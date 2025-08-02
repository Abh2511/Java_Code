interface B
{
    int mul(int a ,int b); // Abstract Method
}
class Product implements B
{
    public int mul(int a ,int b)
    {
        return a * b;
    }
}
public class MultiplicationInterference
{
    public static void main(String [] args)
    {
        Product obj = new Product();
        int result =  obj.mul(10,20);
        System.out.println("Multiplication of the two number is = " +result);
    }
}
