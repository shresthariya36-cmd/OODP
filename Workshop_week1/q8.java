package Workshop_week1;
import java.util.Scanner;

public class q8 {
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int num1 = input.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = input.nextInt();

        System.out.println("Addition: " + num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println("Subtraction: " + num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println("Multiplication: " + num1 + " * " + num2 + " = " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division: " + num1 + " / " + num2 + " = " + ((double) num1 / num2));
        } else {
            System.out.println("Division: cannot divide by zero");
        }

        input.close();
    }

}
