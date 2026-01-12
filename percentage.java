import java.util.Scanner;

public class Percentage
{
    public static void main(String[] args) 
    {
        Scanner read = new Scanner(System.in);

        int om; 
        int mm;
        double p;

        System.out.println("Enter obtained marks:");
        om = read.nextInt();

        System.out.println("Enter maximum marks:");
        mm = read.nextInt();

        p = 1.0 * om / mm * 100;

        System.out.println("Percentage: " + p);

    }
}

