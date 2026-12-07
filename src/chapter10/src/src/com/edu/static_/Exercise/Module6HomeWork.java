package src.com.edu.static_.Exercise;

public class Module6HomeWork {
    public static void main(String[] args) {
        CashRegister register1 = new CashRegister();
        CashRegister register2 = new CashRegister();

//        register1
        register1.checkout(100.0);
        register1.checkout(3, 6.0);

//        register2
        register2.checkout(200.0);
        register2.checkout(5, 3.0);

        System.out.println("Register 1:");
        System.out.println("Total items: " + register1.getItems());
        System.out.println("Total cash: " + register1.getTotalCash());
        System.out.println("Average price per item: "
                + register1.getAveragePricePerItem());

        System.out.println();

        System.out.println("Register 2:");
        System.out.println("Total items: " + register2.getItems());
        System.out.println("Total cash: " + register2.getTotalCash());
        System.out.println("Average price per item: "
                + register2.getAveragePricePerItem());

        System.out.println();

        System.out.println("Number of registers: "
                + CashRegister.getRegisterCount());

        System.out.println("Total items for all registers: "
                + CashRegister.getAllItems());

        System.out.println("Total cash for all registers: "
                + CashRegister.getAllTotalCash());
    }
}


class CashRegister {
    private int items = 0;
    private double totalCash = 0.0;

    private static int registerCount = 0;
    private static int allItems = 0;
    private static double allTotalCash = 0.0;

    public CashRegister() {
        registerCount++;
    }

    public void checkout(double cashReceived) {
        items++;
        totalCash += cashReceived;

        allItems++;
        allTotalCash += cashReceived;
    }

    public void checkout(int numberOfItems, double pricePerItem) {
        items += numberOfItems;
        totalCash += numberOfItems * pricePerItem;

        allItems += numberOfItems;
        allTotalCash += numberOfItems * pricePerItem;
    }

    public void cashout() {
        allItems -= items;
        allTotalCash -= totalCash;

        items = 0;
        totalCash = 0.0;
    }

    public int getItems() {
        return items;
    }

    public double getTotalCash() {
        return totalCash;
    }

    public double getAveragePricePerItem() {
        if (items == 0) {
            return 0.0;
        }
        return totalCash / items;
    }

    public static int getRegisterCount() {
        return registerCount;
    }

    public static int getAllItems() {
        return allItems;
    }

    public static double getAllTotalCash() {
        return allTotalCash;
    }


}