package InnerClass;

public class DemoInnerClass2
{
    public static void main(String args [])
    {
        SubClass1 ob1 = new SubClass1 (); // OuterClass Object
        ob1.m1(); // OuterClass method_Call
        SubClass1.SubClass2 ob2 = ob1.new SubClass2();
        ob2.m2(); // Instance method _Call
//        SubClass1.SubClass2.m22(); // Static method_call

    }
}
