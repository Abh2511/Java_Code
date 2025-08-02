package INTERFACE;
import java.util.*;
import INTERFACE.*;
public class DemoPractice {
    public static void main(String args[]) {
        Add ob = new Add();
        Sub ob1 = new Sub();
        Div ob2 = new Div();
        Multi ob3 = new Multi();

        System.out.println("Addition"+ob.Calculate(22,22));
        System.out.println("Substratcion"+ob.Calculate(33,22));
        System.out.println("Division"+ob.Calculate(48,22));
        System.out.println("Multiplication"+ob.Calculate(22,33));


    }
}