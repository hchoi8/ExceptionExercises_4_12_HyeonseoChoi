package ex412;

import java.util.Random;
import java.util.Scanner;

public class RandomArrayLookup {
    public static void main(String[] args) {
        double[] values = new double[50];
        Random rnd = new Random();

        for (int i = 0; i < values.length; i++) {
            values[i] = rnd.nextDouble(); // 0.0 <= x < 1.0
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("Array of 50 random doubles created. Valid indices: 0–49.");
        while (true) {
            try {
                System.out.print("Enter an index (0–49) or 'q' to quit: ");
                String line = sc.nextLine().trim();
                if (line.equalsIgnoreCase("q")) break;

                int idx = Integer.parseInt(line);
                System.out.println("values[" + idx + "] = " + values[idx]);
            } catch (NumberFormatException e) {
                System.out.println("That wasn't an integer. Try again.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Index out of range. Please enter a number from 0 to 49.");
            }
        }
        sc.close();
    }
}