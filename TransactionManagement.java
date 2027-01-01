public class TransactionManagement {

    private StockManagement stockManagement;

    public TransactionManagement(StockManagement sm) {
        this.stockManagement = sm;
    }

    // Record product purchase
    public void purchaseProduct(int id, int quantity) {

        System.out.println("\n--- PURCHASE RECORD ---");

        stockManagement.increaseStock(id, quantity);
    }

    // Record product sale
    public void sellProduct(int id, int quantity) {

        System.out.println("\n--- SALES RECORD ---");

        stockManagement.decreaseStock(id, quantity);
    }
}