import java.util.List;
public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        for(;;){
            System.out.println("Welcome to ShopSphere Inventory Hub!");
            System.out.println("1. Add Product \n2. List Products \n3. Increase Stock \n4. Decrease Stock \n5. Low Stock Alert \n6. Exit");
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
                            System.out.println("Product added successfully!");
                        } else {
                            System.out.println("Failed to add product. Please check the details and try again.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    // List Products logic
                    List<Product> products = inventory.listProducts();
                    if(products.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        System.out.println("Product List:");
                    }
                    for (Product item : products) {
                        System.out.println("ID: " + item.getId() + ", Name: " + item.getName() + ", Price: " + item.getPrice() + ", Stock Quantity: " + item.getStockQuantity());
                    }
                    break;
                case 3:
                    // Increase Stock logic
                    int increaseId = InputHelper.getIntInput("Enter Product ID to increase stock: ");
                    Product productToIncrease = inventory.findById(increaseId);
                    if (productToIncrease != null) {
                        int quantity = InputHelper.getIntInput("Enter quantity to add: ");
                        if(productToIncrease.increaseStock(quantity)) {
                            System.out.println("Stock increased successfully! New Stock Quantity: " + productToIncrease.getStockQuantity());
                        } else {
                            System.out.println("Failed to increase stock. Check the quantity and try again.");
                        }
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;
                case 4:
                    // Decrease Stock logic
                    int decreaseId = InputHelper.getIntInput("Enter Product ID to decrease stock: ");
                    Product productToDecrease = inventory.findById(decreaseId);
                    if (productToDecrease != null) {
                        int quantity = InputHelper.getIntInput("Enter quantity to remove: ");
                        if(productToDecrease.decreaseStock(quantity)) {
                            System.out.println("Stock decreased successfully! New Stock Quantity: " + productToDecrease.getStockQuantity());
                        } else {
                            System.out.println("Failed to decrease stock. Check the quantity and try again.");
                        }
                    }
                    else {
                        System.out.println("Product not found.");
                    }
                    break;
                case 5:
                    // Low Stock Alert logic
                    int threshold = InputHelper.getIntInput("Enter low stock threshold: ");
                    List<Product> lowStockProducts = inventory.getLowStockProducts(threshold);
                    if(lowStockProducts == null){
                        System.out.println("Threshold cannot be negative.");
                    } else if(lowStockProducts.isEmpty()) {
                        System.out.println("No products are below the specified threshold.");
                    } else {
                        System.out.println("Low stock products:");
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
