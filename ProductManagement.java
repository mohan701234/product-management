
import java.util.ArrayList;

public class ProductManagement {

    private ArrayList<Product> products = new ArrayList<>();

    // Add product
    public boolean addProduct(Product p) {

        if (p.getId() <= 0) {
            System.out.println("Invalid Product ID!");
            return false;
        }

        if (p.getName() == null || p.getName().trim().isEmpty()) {
            System.out.println("Product name cannot be empty!");
            return false;
        }

        if (p.getPrice() < 0 || p.getQuantity() < 0 || p.getMinStock() < 0) {
            System.out.println("Invalid product details!");
            return false;
        }

        if (searchProduct(p.getId()) != null) {
            System.out.println("Product ID already exists!");
            return false;
        }

        products.add(p);
        System.out.println("Product added successfully!");
        return true;
    }

    // View all products
    public void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product p : products) {
            p.display();
            System.out.println("------------------");
        }
    }

    // Search product
    public Product searchProduct(int id) {

        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // Update product
    public boolean updateProduct(int id, String name,
                                 double price, int minStock) {

        Product p = searchProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return false;
        }

        if (name == null || name.trim().isEmpty() ||
            price < 0 || minStock < 0) {
            System.out.println("Invalid product details!");
            return false;
        }

        p.setName(name);
        p.setPrice(price);
        p.setMinStock(minStock);

        System.out.println("Product updated successfully!");
        return true;
    }

    // Get all products
    public ArrayList<Product> getAllProducts() {
        return products;
    }
}
