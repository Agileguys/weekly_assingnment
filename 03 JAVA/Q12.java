import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float base = input.nextFloat();
        float height = input.nextFloat();

        float area = (base * height) / 2;
        float areaInSqInches = area / 6.4516f;

        System.out.println("The area of the triangle in sq in is " + areaInSqInches + " and sq cm is " + area);
    }
}
