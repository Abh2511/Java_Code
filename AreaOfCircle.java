interface R
{
    double radius(double radius);
}
class Area implements R
{
    public double radius (double radius)
    {
        return  3.14 * radius* radius ;
    }
}
public class AreaOfCircle
{
    public static void main(String [] args)
    {
        Area obj = new Area();
        double radius = 8;
        double result = obj.radius(radius);
        System.out.println("The radius of the circel is = " +result);
    }
}
