package PRACTICE_ASIGNMENT;

//Define a method which returns the least number among two numbers.
//Write the method with the following specifications:
//Name of method: getLeastNum() // which accepts two integer values as argument and return the least value.
//Arguments: two argument of type integer
//Return type: an integer value
//Specifications: The value returned by the method getLeastNum() is determined by the following rules:
//If any of the given numbers are negative, return -1.
//If any of the given numbers are zero, return -2.
//If the given numbers are positive, return the least number.


public class Prog3
{
    public static int getLeastNum(int num1, int num2)
    {
        if ((num1 & num2) < 0) {
            return -1;
        } else if ((num1 & num2) == 0) {
            return -2;
        }
        else {
            return -3;
        }
    }
    public static void main(String args[]) {
        System.out.println(getLeastNum(-11, 22));


    }
}

