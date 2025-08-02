package I_H_R_C_E;
class Parent
{
    int age =50;
    void showAge()
    {
        System.out.println("Parent age:"+age);

    }

}

public class Child extends Parent
 {
    void display()
    {
        System.out.println("Accessing parent instance variable:"+age);
        showAge();
    }
}
