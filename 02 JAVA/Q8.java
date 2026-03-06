import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        double km;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the distance in kilometers: ");
        km = input.nextDouble();
        double miles = km * 0.6;
        System.out.println("The total miles is " + String.format("%.2f", miles) + " mile for the given " + String.format("%.2f", km) + " km");
    
        input.close();
    }
}