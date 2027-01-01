public class ReportGeneration {

    private ProductManagement productManagement;

    public ReportGeneration(ProductManagement pm) {
        this.productManagement = pm;
    }

    // Display all products
    public void generateAllProductsReport() {

        System.out.println("\n===== ALL PRODUCTS REPORT =====");

        if (productManagement.getAllProducts().isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product p : productManagement.getAllProducts()) {
            p.display();
            System.out.println("----------------------");
        }
    }

    // Generate low stock report
    public void generateLowStockReport() {

        System.out.println("\n===== LOW STOCK REPORT =====");

        boolean found = false;

        for (Product p : productManagement.getAllProducts()) {

            if (p.getQuantity() <= p.getMinStock()) {

                p.display();
                System.out.println("----------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No low-stock products!");
        }
    }

    // Total number of products
    public void generateProductCount() {

        int count = productManagement.getAllProducts().size();

        System.out.println("Total Products: " + count);
    }

    // Total stock quantity
    public void generateTotalStock() {

        int total = 0;

        for (Product p : productManagement.getAllProducts()) {
            total += p.getQuantity();
        }

        System.out.println("Total Stock Quantity: " + total);
    }
}