package I_H_R_C_E;

public class Student extends Person
{
    String grade;

    void displayStudentInfo()

    {
        System.out.println("The Grade is :"+grade);
        showInfo(); // Inherited Method
    }
}
