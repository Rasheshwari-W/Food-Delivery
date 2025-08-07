package com.ap.test;

import java.util.Scanner;

import com.ap.admin.Admin;
import com.ap.customer.Customer;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Admin admin = new Admin();
        Customer customer = new Customer();

        while (true) {
            System.out.println("\n--- Mini Food Ordering System ---");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> admin.showAdminMenu();
                case 2 -> customer.startOrder();
                case 3 -> {
                    System.out.println("Thank you for using the system!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
