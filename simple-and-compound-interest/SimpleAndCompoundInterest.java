import java.util.Scanner;

public class SimpleAndCompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter time (years): ");
        int time = sc.nextInt();

        System.out.print("Enter compounding frequency: ");
        int compoundingFrequency = sc.nextInt();

        if (principal <= 0 || rate < 0 || time < 0 || compoundingFrequency <= 0) {
            System.out.println("Error: Invalid input values.");
            sc.close();
            return;
        }

        double decimalRate = rate / 100.0;
        double si = principal * decimalRate * time;
        double amount = principal * Math.pow(1 + decimalRate / compoundingFrequency, compoundingFrequency * time);
        double ci = amount - principal;

        System.out.printf("Simple Interest: %.2f%n", si);
        System.out.printf("Compound Interest: %.2f%n", ci);

        sc.close();
    }
}