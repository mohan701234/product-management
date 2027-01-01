public class StockManagement {

    private ProductManagement productManagement;

    public StockManagement(ProductManagement pm) {
        this.productManagement = pm;
    }

    // Increase stock
    public void increaseStock(int id, int quantity) {

        Product p = productManagement.searchProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        p.setQuantity(p.getQuantity() + quantity);

        System.out.println("Stock increased successfully!");
    }

    // Decrease stock
    public void decreaseStock(int id, int quantity) {

        Product p = productManagement.searchProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (p.getQuantity() < quantity) {
            System.out.println("Insufficient stock!");
            return;
        }

        p.setQuantity(p.getQuantity() - quantity);

        System.out.println("Stock decreased successfully!");
    }

    // Check stock
    public void checkStock(int id) {

        Product p = productManagement.searchProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.println("Available Stock: "
                           + p.getQuantity());
    }
}