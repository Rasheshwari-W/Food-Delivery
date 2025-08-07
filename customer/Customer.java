package com.ap.customer;


import java.util.Scanner;

import com.ap.delivery.DeliveryService;
import com.ap.discount.DiscountManager;
import com.ap.discount.DiscountStrategy;
import com.ap.invoice.Invoice;
import com.ap.invoice.InvoiceBuilder;
import com.ap.menu.MenuItem;
import com.ap.menu.MenuManager;
import com.ap.order.Order;
import com.ap.order.OrderItem;
import com.ap.payment.Payment;
import com.ap.payment.PaymentFactory;

public class Customer {
    private final Scanner sc = new Scanner(System.in);

    public void startOrder() {
        if (MenuManager.getAllItems().isEmpty()) {
            System.out.println("Menu is empty. Please contact admin.");
            return;
        }

        Order order = new Order();
        System.out.println("\n--- Place Your Order ---");
        MenuManager.viewMenu();

        while (true) {
            System.out.print("Enter item name (or type 'done' to finish): ");
            String itemName = sc.nextLine();

            if (itemName.equalsIgnoreCase("done")) break;

            MenuItem item = MenuManager.getItem(itemName);
            if (item == null) {
                System.out.println("Item not found. Try again.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            sc.nextLine(); // clear buffer

            order.addItem(new OrderItem(item, qty));
        }

        if (order.getItems().isEmpty()) {
            System.out.println("No items selected. Order cancelled.");
            return;
        }

        // Apply discount
        DiscountStrategy discount = DiscountManager.getStrategy();
        double discountAmount = discount.applyDiscount(order.getTotal());
        double finalTotal = order.getTotal() - discountAmount;

        // Choose payment method
        System.out.println("Choose Payment Method:");
        System.out.println("1. Cash\n2. UPI");
        System.out.print("Enter choice: ");
        int payChoice = sc.nextInt();
        sc.nextLine(); // clear buffer

        Payment payment = PaymentFactory.getPayment(payChoice);
        if (payment == null) {
            System.out.println("Invalid payment option. Order cancelled.");
            return;
        }

        // Assign delivery partner
        String deliveryPartner = DeliveryService.assignPartner();

        // Build and print invoice
        Invoice invoice = new InvoiceBuilder()
                .setOrder(order)
                .setDiscount(discountAmount)
                .setFinalTotal(finalTotal)
                .setPaymentMode(payment.getPaymentMode())
                .setDeliveryPartner(deliveryPartner)
                .build();

        invoice.print();
    }
}

