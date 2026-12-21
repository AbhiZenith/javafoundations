import java.util.Scanner;

public class SwapWithoutThirdVariable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int firstNum = sc.nextInt();

        System.out.print("Enter another integer: ");
        int secondNum = sc.nextInt();

        System.out.println("\nBefore swapping:");
        System.out.println("First Number: " + firstNum + ", Second Number: " + secondNum);

        firstNum = firstNum + secondNum;
        secondNum = firstNum - secondNum;
        firstNum = firstNum - secondNum;

        System.out.println("\nAfter swapping:");
        System.out.println("First Number: " + firstNum + ", Second Number: " + secondNum);

        sc.close();
    }
}