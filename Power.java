import java.util.Scanner;

public class Power
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Voltmeter reading: ");
        double volts = input.nextDouble();

        System.out.print("Enter Ampere reading: ");
        double amperes = input.nextDouble();

        double watts = volts * amperes;

        System.out.println("Power: " + watts + " Watts");

    }
}
