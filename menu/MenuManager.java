package com.ap.menu;


import java.util.*;

public class MenuManager {
    private static final Map<String, MenuItem> menu = new LinkedHashMap<>();

    public static void addItem(String name, double price) {
        menu.put(name.toLowerCase(), new MenuItem(name, price));
        System.out.println("Item added to menu.");
    }

    public static void removeItem(String name) {
        if (menu.remove(name.toLowerCase()) != null)
            System.out.println("Item removed.");
        else
            System.out.println("Item not found.");
    }

    public static void viewMenu() {
        System.out.println("\n--- Menu ---");
        if (menu.isEmpty()) {
            System.out.println("Menu is empty.");
        } else {
            menu.values().forEach(System.out::println);
        }
    }

    public static MenuItem getItem(String name) {
        return menu.get(name.toLowerCase());
    }

    public static Collection<MenuItem> getAllItems() {
        return menu.values();
    }
}

