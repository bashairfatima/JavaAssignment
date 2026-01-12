
import java.util.Scanner;

public class Trapezoid
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length of first side of trapezoid: ");
        double a = input.nextDouble();

        System.out.print("Enter length of second side of trapezoid b: ");
        double b = input.nextDouble();

        System.out.print("Enter the height: ");
        double h = input.nextDouble();

        double A = h * (a + b) / 2;

        System.out.println("Area of Trapezoid: " + A);

    }
}