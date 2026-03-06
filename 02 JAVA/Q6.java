public class Q6 {
    public static void main(String[] args) {
        double fees = 125000;
        double discount = 0.10;
        double discountedAmount = fees * discount;
        double discountedFees = fees - discountedAmount;
        System.out.println("The discounted amount is INR " + discountedAmount + " and final discounted fees is INR " + discountedFees);
    }
}