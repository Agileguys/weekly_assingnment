import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float distanceInFeet = input.nextFloat();
        float distanceInYards = distanceInFeet/3;
        float distanceInMiles = distanceInFeet/5280;

        System.out.println("The distance in yards is " + distanceInYards + " while the distance in miles is " + distanceInMiles);
    }
}