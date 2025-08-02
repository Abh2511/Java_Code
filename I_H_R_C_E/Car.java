package I_H_R_C_E;

public class Car extends Vehicle
{
    int speed =100;
    void displaySpedd()
    {
        System.out.println("Car Speed:"+speed+"Km/hr");
        System.out.println("Vehicle Speed using super"+super.speed+"km/hr");

    }

}
