import java.util.Scanner;

public class RadiusCalulator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the velocity (in meters per second):");
        double velocity = scanner.nextDouble();
        System.out.println("Enter the degrees per second :");
        double degPerSecond = scanner.nextDouble();

        double time = 360 / degPerSecond;
        double radius = (velocity * time) / (2 * Math.PI);

        System.out.println("The radius of the circle is: " + radius);
        scanner.close();
    }
}
