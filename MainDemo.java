package core;

import core.exceptions.InsufficientStockException;
import core.models.*;
import core.operations.InventoryService;

import java.util.ArrayList;
import java.util.List;

public class MainDemo {

    public static void main(String[] args) {
        InventoryService service = new InventoryService();

        Product laptop = new Product(1, "SKU-101", "Laptop Pro", "Workstation", 1, 1, 900.0, 1200.0, 10, 3);
        Product mouse = new Product(2, "SKU-102", "Wireless Mouse", "Accessories", 1, 1, 25.0, 50.0, 2, 5);

        List<Product> products = new ArrayList<>();
        products.add(laptop);
        products.add(mouse);

        StockTransaction inTx = service.addStock(laptop, 5, 1, "Receiving items");
        System.out.println("Added: " + inTx.getQuantity() + " | Current: " + laptop.getCurrentQuantity());

        StockTransaction outTx = service.deductStock(laptop, 4, 1, "Order sales");
        System.out.println("Deducted: " + outTx.getQuantity() + " | Current: " + laptop.getCurrentQuantity());

        try {
            service.deductStock(mouse, 20, 1, "Large sale");
        } catch (InsufficientStockException e) {
            System.out.println("Handled: " + e.getMessage() + " [Available: " + e.getAvailableQuantity() + ", Requested: " + e.getRequestedQuantity() + "]");
        }

        List<StockAlert> alerts = service.scanForAlerts(products);
        for (StockAlert alert : alerts) {
            System.out.println("Alert: " + alert.getProductName() + " | Status: " + alert.getAlertType());
        }

        InventoryFinancialSummary summary = service.generateFinancialSummary(products);
        System.out.println("Total Cost Value: $" + summary.getTotalCostValue());
        System.out.println("Total Selling Value: $" + summary.getTotalSellingValue());
        System.out.println("Total Profit: $" + summary.getTotalPotentialProfit());
    }
}
