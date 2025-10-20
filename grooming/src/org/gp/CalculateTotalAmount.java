package org.gp;

import java.util.Scanner;

public class CalculateTotalAmount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        double totalAmount = 0.0;

        for (int i = 0; i < n; i++) {
            int itemId = scanner.nextInt();
            int numberOfUnits = scanner.nextInt();
            totalAmount += calculateItemAmount(itemId, numberOfUnits);
        }

        System.out.printf("%.2f", totalAmount);
    }

    private static double calculateItemAmount(int itemId, int numberOfUnits) {
        // Your logic to calculate the amount for each item goes here
        // You can use a database or predefined values for item prices
        // For this example, let's assume a simple calculation
        double itemPrice = getItemPrice(itemId); // Replace this with your actual logic
        return itemPrice * numberOfUnits;
    }

    private static double getItemPrice(int itemId) {
        // Replace this with your logic to fetch the item price from your data source
        // For this example, let's assume some predefined item prices
        switch (itemId) {
            case 26521:
                return 600.00; // Item price for item 26521
            case 16521:
                return 150.00; // Item price for item 16521
            // Add more cases for other items if needed
            default:
                return 0.0; // Default price if item not found
        }
    }
}

