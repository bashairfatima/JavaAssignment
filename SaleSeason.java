
import java.util.Scanner;

public class SaleSeason
{
    public static void main(String[] args)
     {
         Scanner input = new Scanner(System.in);

        System.out.print("Enter original selling price: ");
        double originalPrice = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        double discountAmount = originalPrice * (discountPercent / 100);
        double finalPrice = originalPrice - discountAmount;

        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Final Discounted Price: " + finalPrice);

    }
}

    


    

