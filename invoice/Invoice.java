package com.ap.invoice;

import java.util.List;

import com.ap.order.OrderItem;

public class Invoice {
    private final List<OrderItem> items;
    private final double subtotal;
    private final double discount;
    private final double finalTotal;
    private final String paymentMode;
    private final String deliveryPartner;

    public Invoice(List<OrderItem> items, double subtotal, double discount,
                   double finalTotal, String paymentMode, String deliveryPartner) {
        this.items = items;
        this.subtotal = subtotal;
        this.discount = discount;
        this.finalTotal = finalTotal;
        this.paymentMode = paymentMode;
        this.deliveryPartner = deliveryPartner;
    }

    public void print() {
        System.out.println("\n--- INVOICE ---");
        for (OrderItem item : items) {
            System.out.println(item);
        }
        System.out.println("Subtotal      : ₹" + subtotal);
        System.out.println("Discount      : ₹" + discount);
        System.out.println("Final Total   : ₹" + finalTotal);
        System.out.println("Payment Mode  : " + paymentMode);
        System.out.println("Delivery By   : " + deliveryPartner);
        System.out.println("Thank you for ordering!");
    }
}

