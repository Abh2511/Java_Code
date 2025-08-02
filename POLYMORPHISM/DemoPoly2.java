package POLYMORPHISM;

public class DemoPoly2
{
    public static void main(String args [])
    {
        SubClass1 ob1 = new SubClass1(); // Outer class Object.
      //  SubClass1.SubClass2 ob2 = ob1.new SubClass2();
        ob1.access(123); // OuterClasss Method Call
    }
}
