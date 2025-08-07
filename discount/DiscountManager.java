package com.ap.discount;


import java.util.Scanner;

public class DiscountManager {
    private static DiscountStrategy strategy = new FlatDiscount();

    public static void setDiscountStrategy() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select Discount Strategy:");
        System.out.println("1. No Discount");
        System.out.println("2. Flat ₹50 off if total > ₹500");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        strategy = switch (ch) {
            case 1 -> new NoDiscount();
            case 2 -> new FlatDiscount();
            default -> {
                System.out.println("Invalid choice. Keeping previous strategy.");
                yield strategy;
            }
        };

        System.out.println("Discount strategy updated.");
    }

    public static DiscountStrategy getStrategy() {
        return strategy;
    }
}

