import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double fees;
        System.out.print("Enter the fees amount: ");
        fees = input.nextDouble();

        double discount;
        System.out.print("Enter the discount rate: ");
        discount = input.nextDouble();

        double discountedAmount = (fees * discount) / 100;
        double discountedFees = fees - discountedAmount;
        System.out.println("The discounted amount is INR " + discountedAmount + " and final discounted fees is INR " + discountedFees);
    }
}