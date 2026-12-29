import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Inventory {
    private List<Product> products;
    private Map<Integer, Product> productMap;

    public Inventory() {
        this.products = new ArrayList<>();
        this.productMap = new HashMap<>();
    }

    public boolean addProduct(Product product) {
        if(findById(product.getId()) != null) {
            return false; // Product with this ID already exists
        }
        this.products.add(product);
        this.productMap.put(product.getId(), product);
        return true;
    }


    public Product findById(int id) {
        return productMap.get(id);
    }

    public List<Product> listProducts() {
        return new ArrayList<>(this.products);
    }

    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStockProducts = new ArrayList<>();
        if(threshold < 0) {
            return null;
        }
        for (Product product : products) {
            if (product.getStockQuantity() <= threshold) {
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts;
    }
}
