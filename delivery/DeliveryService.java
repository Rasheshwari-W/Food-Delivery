package com.ap.delivery;



import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DeliveryService {
    private static final List<String> partners = new ArrayList<>();
    private static final Random random = new Random();

    static {
        partners.add("Rahul");
        partners.add("Priya");
    }

    public static void addPartner(String name) {
        partners.add(name);
        System.out.println("Delivery partner added.");
    }

    public static String assignPartner() {
        if (partners.isEmpty()) return "Not Available";
        return partners.get(random.nextInt(partners.size()));
    }
}

