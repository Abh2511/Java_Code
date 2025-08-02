package I_H_R_C_E;

public class Calculator
{
    // Overloaded methods
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(5, 10));          // Calls int add(int, int)
        System.out.println(calc.add(2.5, 3.5));        // Calls double add(double, double)
        System.out.println(calc.add(1, 2, 3));         // Calls int add(int, int, int)
    }
}


