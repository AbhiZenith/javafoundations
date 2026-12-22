import java.util.Scanner;

public class AreaAndPerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        if (length <= 0 || width <= 0) {
            System.out.println("Error: Length and width must be positive.");
            sc.close();
            return;
        }

        double area = length * width;
        double perimeter = 2 * (length + width);

        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Perimeter: %.2f%n", perimeter);

        sc.close();
    }
}