public class Product {
    private final int id;
    private final String name;
    private final double price;
    private int stockQuantity;

    public Product(int id, String name, double price, int stockQuantity) {

        if(id < 0) {
            throw new IllegalArgumentException("Product ID cannot be negative.");
        }
        if(name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if(price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if(stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;

    }

    public int getId() {
        return this.id;
    }


    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }


    public int getStockQuantity() {
        return this.stockQuantity;
    }

    public boolean increaseStock(int amount) {
        if(amount > 0 ) {
            this.stockQuantity += amount;
            return true;
        }
        return false;
    }

    public boolean decreaseStock(int amount) {
        if(amount > 0 && amount <= this.stockQuantity) {
            this.stockQuantity -= amount;
            return true;
        }
        return false;
    }

    
}
