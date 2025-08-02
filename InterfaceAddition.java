interface Addition
{
    int add(int a, int b);  // Abstract method
}

// Implement the interface in a class
class Calculator implements Addition {
    public int add(int a, int b) {
        return a + b;
    }
}

public class InterfaceAddition
{
    public static void main (String [] args)
    {
        Calculator obj = new Calculator();
        int result =  obj.add(1,20);
        System.out.println("Sum: " + result);

    }
}
