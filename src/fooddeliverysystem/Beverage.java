package fooddeliverysystem;

public class Beverage {
    private String beverageName;
    private int beverageQuantity;
    private double beveragePrice;

    public Beverage(String beverageName, int beverageQuantity, double beveragePrice) {
        this.beverageName = beverageName;
        this.beverageQuantity = beverageQuantity;
        this.beveragePrice = beveragePrice;
    }

    public String getBeverageName() {
        return beverageName;
    }

    public void setBeverageName(String beverageName) {
        this.beverageName = beverageName;
    }

    public int getBeverageQuantity() {
        return beverageQuantity;
    }

    public void setBeverageQuantity(int beverageQuantity) {
        this.beverageQuantity = beverageQuantity;
    }

    public double getBeveragePrice() {
        return beveragePrice;
    }

    public void setBeveragePrice(double beveragePrice) {
        this.beveragePrice = beveragePrice;
    }

    @Override
    public String toString() {
        return beverageName + " x" + beverageQuantity;
    }
}