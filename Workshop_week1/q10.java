package Workshop_week1;
import java.util.Scanner;

public class q10 {
	 public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Enter the quantity: ");
	        int quantity = input.nextInt();
	        System.out.print("Enter the price per item: ");
	        double price = input.nextDouble();

	        double totalCost = quantity * price;

	        System.out.println("Total cost = " + totalCost);

	        input.close();
	    }

}
