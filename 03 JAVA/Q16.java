import java.util.Scanner;

public class Q16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float number1 = input.nextFloat();
        float number2 = input.nextFloat();
        float quotient = number1/number2;
        float remainder = number1%number2;

        System.out.println("The Quotient is " + quotient + " and remainder is " + remainder + " of two numbers " + number1 + " and " + number2);
    }
}
