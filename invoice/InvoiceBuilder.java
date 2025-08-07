package com.ap.invoice;

import java.util.List;

import com.ap.order.Order;
import com.ap.order.OrderItem;

public class InvoiceBuilder {
    private List<OrderItem> items;
    private double subtotal;
    private double discount;
    private double finalTotal;
    private String paymentMode;
    private String deliveryPartner;

    public InvoiceBuilder setOrder(Order order) {
        this.items = order.getItems();
        this.subtotal = order.getTotal();
        return this;
    }

    public InvoiceBuilder setDiscount(double discount) {
        this.discount = discount;
        return this;
    }

    public InvoiceBuilder setFinalTotal(double finalTotal) {
        this.finalTotal = finalTotal;
        return this;
    }

    public InvoiceBuilder setPaymentMode(String mode) {
        this.paymentMode = mode;
        return this;
    }

    public InvoiceBuilder setDeliveryPartner(String partner) {
        this.deliveryPartner = partner;
        return this;
    }

    public Invoice build() {
        return new Invoice(items, subtotal, discount, finalTotal, paymentMode, deliveryPartner);
    }
}
