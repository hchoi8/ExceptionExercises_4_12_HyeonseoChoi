package ex412;

import java.util.Scanner;

public class AdditionCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter first integer: ");
            int a = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter second integer: ");
            int b = Integer.parseInt(sc.nextLine().trim());

            System.out.println("Sum: " + (a + b));
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integers only.");
        } finally {
            sc.close();
        }
    }
}





