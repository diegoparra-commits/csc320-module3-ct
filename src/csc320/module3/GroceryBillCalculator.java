package csc320.module3;

import java.util.Scanner;

public class GroceryBillCalculator {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);

        System.out.println("=== Grocery Bill Calculator (Family of Four) ===");

        System.out.print("Enter coupon amount as a decimal (example .10 for 10%): ");
        double coupon = scnr.nextDouble();

        if (coupon > 1.0 || coupon <= 0.0) {
            System.out.println("Invalid coupon amount. Setting coupon to 10% (.10).");
            coupon = 0.10;
        }

        System.out.print("Enter grocery bill for Week 1: ");
        double week1 = scnr.nextDouble();

        System.out.print("Enter grocery bill for Week 2: ");
        double week2 = scnr.nextDouble();

        System.out.print("Enter grocery bill for Week 3: ");
        double week3 = scnr.nextDouble();

        System.out.print("Enter grocery bill for Week 4: ");
        double week4 = scnr.nextDouble();

        double monthlyTotal = week1 + week2 + week3 + week4;
        double weeklyAverage = monthlyTotal / 4.0;

        double monthlyTotalWithCoupon = monthlyTotal * (1.0 - coupon);
        double weeklyAverageWithCoupon = monthlyTotalWithCoupon / 4.0;

        System.out.println("\n=== Results ===");
        System.out.printf("Coupon Used: %.0f%%%n", coupon * 100);
        System.out.printf("Monthly Total (No Coupon): $%.2f%n", monthlyTotal);
        System.out.printf("Weekly Average (No Coupon): $%.2f%n", weeklyAverage);
        System.out.printf("Monthly Total (With Coupon): $%.2f%n", monthlyTotalWithCoupon);
        System.out.printf("Weekly Average (With Coupon): $%.2f%n", weeklyAverageWithCoupon);

        scnr.close();
    }
}