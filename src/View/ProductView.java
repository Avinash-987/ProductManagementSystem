package View;
import Model.Product;
import java.util.List;

public class ProductView {
    public void displayProduct(Product product) {
        System.out.println("Product ID: " + product.getId());
        System.out.println("Product Name: " + product.getName());
        System.out.println("Product Price: ₹" + product.getPrice());
        System.out.println("---------------------------");
    }

    public void displayAllProducts(List<Product> products) {
        for (Product p : products) {
            displayProduct(p);
        }
    }
}

