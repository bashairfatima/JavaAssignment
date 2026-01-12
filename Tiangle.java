import java.util.Scanner;

public class Triangle
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("enter length of first side of the triangle: ");
        double a = input.nextDouble();

        System.out.print("Enter length of second side of triangle: ");
        double b = input.nextDouble();

        System.out.print("Enter length of third side of triangle: ");
        double c = input.nextDouble();

        double s = (a + b + c) / 2;

        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

        System.out.println("The Area of the Triangle is: " + area);

    }
}
