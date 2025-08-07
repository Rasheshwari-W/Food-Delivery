package com.ap.admin;


import java.util.Scanner;

import com.ap.delivery.DeliveryService;
import com.ap.discount.DiscountManager;
import com.ap.menu.MenuManager;

public class Admin {
    private final Scanner sc = new Scanner(System.in);

    public void showAdminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View Menu");
            System.out.println("2. Add Menu Item");
            System.out.println("3. Remove Menu Item");
            System.out.println("4. Set Discount Rule");
            System.out.println("5. Add Delivery Partner");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (ch) {
                case 1 -> MenuManager.viewMenu();
                case 2 -> {
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    MenuManager.addItem(name, price);
                }
                case 3 -> {
                    System.out.print("Enter item name to remove: ");
                    String item = sc.nextLine();
                    MenuManager.removeItem(item);
                }
                case 4 -> DiscountManager.setDiscountStrategy();
                case 5 -> {
                    System.out.print("Enter delivery partner name: ");
                    String name = sc.nextLine();
                    DeliveryService.addPartner(name);
                }
                case 6 -> {
                    System.out.println("Returning to main menu...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}

