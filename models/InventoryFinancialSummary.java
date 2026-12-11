package core.models;

public class InventoryFinancialSummary {
    private int totalProductsCount;
    private int totalUnitsInStock;
    private double totalCostValue;
    private double totalSellingValue;
    private double totalPotentialProfit;
    private int lowStockCount;
    private int outOfStockCount;

    public InventoryFinancialSummary(int totalProductsCount, int totalUnitsInStock, double totalCostValue,
                                     double totalSellingValue, double totalPotentialProfit,
                                     int lowStockCount, int outOfStockCount) {
        this.totalProductsCount = totalProductsCount;
        this.totalUnitsInStock = totalUnitsInStock;
        this.totalCostValue = totalCostValue;
        this.totalSellingValue = totalSellingValue;
        this.totalPotentialProfit = totalPotentialProfit;
        this.lowStockCount = lowStockCount;
        this.outOfStockCount = outOfStockCount;
    }

    public int getTotalProductsCount() {
        return totalProductsCount;
    }

    public int getTotalUnitsInStock() {
        return totalUnitsInStock;
    }

    public double getTotalCostValue() {
        return totalCostValue;
    }

    public double getTotalSellingValue() {
        return totalSellingValue;
    }

    public double getTotalPotentialProfit() {
        return totalPotentialProfit;
    }

    public int getLowStockCount() {
        return lowStockCount;
    }

    public int getOutOfStockCount() {
        return outOfStockCount;
    }

    public double getProfitMarginPercentage() {
        if (totalCostValue <= 0) {
            return 0.0;
        }
        return (totalPotentialProfit / totalCostValue) * 100.0;
    }
}
