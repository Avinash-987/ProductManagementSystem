package Controller;
import Model.Product;
import View.ProductView;
import java.util.ArrayList;
import java.util.List;

public class ProductController {
    private List<Product> products = new ArrayList<>();
    private ProductView view;

    public ProductController(ProductView view) {
        this.view = view;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void showAllProducts() {
        view.displayAllProducts(products);
    }
}

