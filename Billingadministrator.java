package Lab1;

import java.util.Scanner;

public class Billingadministrator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base bill amount: ");
        double base = sc.nextDouble();

        System.out.print("Enter GST amount: ");
        double gst = sc.nextDouble();

        System.out.print("Enter maintenance charges: ");
        double maintenance = sc.nextDouble();

        double total = base + gst + maintenance;

        double discount;
        if (total > 1000) {
            discount = 0.10;
        } else {
            discount = 0.05;
        }

        double discountAmount = total * discount;
        double finalAmount = total - discountAmount;

        System.out.println("\n--- Bill Breakdown ---");
        System.out.println("Base Amount       : ₹" + base);
        System.out.println("GST               : ₹" + gst);
        System.out.println("Maintenance       : ₹" + maintenance);
        System.out.println("Total Before Disc.: ₹" + total);
        System.out.println("Discount Applied  : " + (discount * 100) + "%");
        System.out.println("Final Total Bill  : ₹" + finalAmount);

        sc.close();
    }
}
