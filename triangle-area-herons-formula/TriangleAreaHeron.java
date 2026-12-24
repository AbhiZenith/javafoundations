import java.util.Scanner;

public class TriangleAreaHeron {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first side: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter second side: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter third side: ");
        double side3 = sc.nextDouble();

        if (side1 <= 0 || side2 <= 0 || side3 <= 0 ||
                side1 + side2 <= side3 ||
                side1 + side3 <= side2 ||
                side2 + side3 <= side1) {
            System.out.println("Error: Invalid triangle sides.");
            sc.close();
            return;
        }

        double s = (side1 + side2 + side3) / 2.0;
        double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));

        System.out.printf("Area: %.2f%n", area);

        sc.close();
    }
}