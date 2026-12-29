
import java.util.List;
public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        for(;;){
            System.out.print(ConsoleColors.RESET);
System.out.println("""
    ╔══════════════════════════════════════════╗
    ║           S H O P S P H E R E            ║
    ║        Inventory Management Hub          ║
    ╚══════════════════════════════════════════╝

        MAIN MENU
        ──────────────────────────────────────

        [1]  Add Product
        [2]  List Products
        [3]  Increase Stock
        [4]  Decrease Stock
        [5]  Low Stock Alert
        [6]  Exit Application

        ──────────────────────────────────────
        """);
            int choice = InputHelper.getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    try {
                        // Add Product logic
                        int id = InputHelper.getIntInput("Enter Product ID: ");
                        String name = InputHelper.getInput("Enter Product Name: ");
                        double price = InputHelper.getDoubleInput("Enter Product Price: ");
                        int stockQuantity = InputHelper.getIntInput("Enter Stock Quantity: ");
                        Product product = new Product(id, name, price, stockQuantity);
                        if(inventory.addProduct(product)) {
                            System.out.println(ConsoleColors.GREEN + "Product added successfully!" + ConsoleColors.RESET);
                        } else {
                            System.out.println(ConsoleColors.RED + "Failed to add product. Please check the details and try again." + ConsoleColors.RESET);
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(ConsoleColors.RED + "Error: " + e.getMessage() + ConsoleColors.RESET);
                    }
                    break;
                case 2:
                    // List Products logic
                    List<Product> products = inventory.listProducts();
                    
                    if(products.isEmpty()) {
                        System.out.println(ConsoleColors.YELLOW + "No products available." + ConsoleColors.RESET);
                    } else {
                        System.out.println("\nProduct INVENTORY");
                    System.out.println("--------------------------------------------------------------");
                    System.out.printf("%-8s %-20s %-15s %8s%n", "ID", "Name", "Price", "Stock Quantity");
                    System.out.println("--------------------------------------------------------------");
                    }
                    for (Product item : products) {
                        System.out.printf("%-8d %-20s %,15.2f %8d%n", item.getId(), item.getName(), item.getPrice(), item.getStockQuantity());
                    }
                    System.out.println("--------------------------------------------------------------");
                    System.out.println(ConsoleColors.CYAN + "Total Products: " + products.size() + ConsoleColors.RESET);
                    break;
                case 3:
                    // Increase Stock logic
                    int increaseId = InputHelper.getIntInput("Enter Product ID to increase stock: ");
                    Product productToIncrease = inventory.findById(increaseId);
                    if (productToIncrease != null) {
                        int quantity = InputHelper.getIntInput("Enter quantity to add: ");
                        if(productToIncrease.increaseStock(quantity)) {
                            System.out.println(ConsoleColors.GREEN + "Stock increased successfully! New Stock Quantity: " + productToIncrease.getStockQuantity() + ConsoleColors.RESET);
                        } else {
                            System.out.println(ConsoleColors.RED + "Failed to increase stock. Check the quantity and try again." + ConsoleColors.RESET);
                        }
                    } else {
                        System.out.println(ConsoleColors.RED + "Product not found." + ConsoleColors.RESET);
                    }
                    break;
                case 4:
                    // Decrease Stock logic
                    int decreaseId = InputHelper.getIntInput("Enter Product ID to decrease stock: ");
                    Product productToDecrease = inventory.findById(decreaseId);
                    if (productToDecrease != null) {
                        int quantity = InputHelper.getIntInput("Enter quantity to remove: ");
                        if(productToDecrease.decreaseStock(quantity)) {
                            System.out.println(ConsoleColors.GREEN + "Stock decreased successfully! New Stock Quantity: " + productToDecrease.getStockQuantity() + ConsoleColors.RESET);
                        } else {
                            System.out.println(ConsoleColors.RED + "Failed to decrease stock. Check the quantity and try again." + ConsoleColors.RESET);
                        }
                    }
                    else {
                        System.out.println(ConsoleColors.RED + "Product not found." + ConsoleColors.RESET);
                    }
                    break;
                case 5:
                    // Low Stock Alert logic
                    int threshold = InputHelper.getIntInput("Enter low stock threshold: ");
                    List<Product> lowStockProducts = inventory.getLowStockProducts(threshold);
                    if(lowStockProducts == null){
                        System.out.println(ConsoleColors.RED + "Threshold cannot be negative." + ConsoleColors.RESET);
                    } else if(lowStockProducts.isEmpty()) {
                        System.out.println(ConsoleColors.YELLOW + "No products are below the specified threshold." + ConsoleColors.RESET);
                    } else {
                        System.out.println(ConsoleColors.CYAN + "Low stock products:" + ConsoleColors.RESET);
                        for (Product lowStockProduct : lowStockProducts) {
                            System.out.println("ID: " + lowStockProduct.getId() + ", Name: " + lowStockProduct.getName() + ", Stock Quantity: " + lowStockProduct.getStockQuantity());
                        }
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }


        }

    }
}
