abstract class Animal
{
    // Abstract method (no body)
    abstract void makeSound();

    // Concrete method
    void sleep() {
        System.out.println("Zzz...");
    }
}

// Subclass (inherits from Animal)
class Dog extends Animal {
    // Must override the abstract method
    void makeSound() {
        System.out.println("Woof!");
    }
}

public class Xyz
{
    public static void main(String [] args)
    {
        Dog myDog = new Dog();
        myDog.makeSound(); // Output: Woof!
        myDog.sleep();     // Output: Zz
    }
}
