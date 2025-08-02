package InnerClass;

public class DemoInnercClass1
{
    public static void main(String args [])
    {
        SubClass ob1 = new SubClass(); //OuterClasses Object
        ob1.m1();
        SubClass.SubClass2 ob2  = new SubClass.SubClass2(); //Static Member InnerClass object.
        ob2.m2(); // InnerClass Instance method_Call
        SubClass.SubClass2.m22(); //InnerClass Static method Call

    }

}
