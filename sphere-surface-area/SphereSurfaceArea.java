import java.util.Scanner;

public class SphereSurfaceArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double radius = sc.nextDouble();

        if (radius <= 0) {
            System.out.println("Error: Radius must be positive.");
            sc.close();
            return;
        }

        double surfaceArea = 4 * Math.PI * radius * radius;

        System.out.printf("Surface Area: %.2f%n", surfaceArea);

        sc.close();
    }
}