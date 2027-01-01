import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductManagement pm = new ProductManagement();
        StockManagement sm = new StockManagement(pm);
        TransactionManagement tm = new TransactionManagement(sm);
        ReportGeneration rg = new ReportGeneration(pm);

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   INVENTORY MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Purchase Stock");
            System.out.println("6. Sell Product");
            System.out.println("7. Check Stock");
            System.out.println("8. Low Stock Report");
            System.out.println("9. Product Count");
            System.out.println("10. Total Stock");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter Minimum Stock: ");
                    int minStock = sc.nextInt();

                    if (price < 0 || quantity < 0 || minStock < 0) {
                        System.out.println("Invalid product details!");
                        break;
                    }

                    Product p = new Product(
                        id, name, price, quantity, minStock
                    );

                    pm.addProduct(p);
                    break;

                case 2:

                    pm.viewProducts();
                    break;

                case 3:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    Product found = pm.searchProduct(id);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Product not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    price = sc.nextDouble();

                    System.out.print("Enter New Minimum Stock: ");
                    minStock = sc.nextInt();

                    if (price < 0 || minStock < 0) {
                        System.out.println("Invalid details!");
                        break;
                    }

                    pm.updateProduct(id, name, price, minStock);
                    break;

                case 5:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Purchase Quantity: ");
                    quantity = sc.nextInt();

                    tm.purchaseProduct(id, quantity);
                    break;

                case 6:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Sales Quantity: ");
                    quantity = sc.nextInt();

                    tm.sellProduct(id, quantity);
                    break;

                case 7:

                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();

                    sm.checkStock(id);
                    break;

                case 8:

                    rg.generateLowStockReport();
                    break;

                case 9:

                    rg.generateProductCount();
                    break;

                case 10:

                    rg.generateTotalStock();
                    break;

                case 11:

                    System.out.println("Thank you for using the system!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 11);

        sc.close();
    }
}