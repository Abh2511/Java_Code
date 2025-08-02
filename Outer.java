public class Outer
{
    private String message = "Hello from Outer class!";

    class Inner {
        void display() {
            System.out.println(message); // Accessing outer class member
        }
    }

    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();
    }
}



