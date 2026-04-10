import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int height;
        System.out.print("Enter your Height in cm: ");
        height = input.nextInt();

        float feet = height / 30.48f;
        float inches = height / 2.54f;

        System.out.println("Your height in cms is: " + height + " while in feet is: " + feet + " and in inches is: " + inches);
    }
}
