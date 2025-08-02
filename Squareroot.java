package Lab1;

import java.util.Scanner;

public class Squareroot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            double squareroot = Math.sqrt(i);
            System.out.printf("Square root of %d is: %.4f%n", i, squareroot);
        }

        sc.close();
    }
}
