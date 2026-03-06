public class Q7 {
    public static void main(String[] args) {
        double radius = 6378;
        double volumeKm = (4.0/3.0)*3.14*radius*radius*radius;
        double volumeMiles = volumeKm * 0.6;
        System.out.println("The volume of Earth in cubic kilometers is: " + String.format("%.2f", volumeKm) + " and in cubic miles is: " + String.format("%.2f", volumeMiles));
    }
}