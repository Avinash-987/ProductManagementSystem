package Main;
import Model.Product;
import View.ProductView;
import Controller.ProductController;
import java.util.Scanner;

public class ProductManagementSystem {
    public static void main(String[] args) {
        ProductView view = new ProductView();
        ProductController controller = new ProductController(view);

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n----- Product Management System -----");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    Product product = new Product(id, name, price);
                    controller.addProduct(product);
                    System.out.println("✅ Product added successfully!");
                    break;

                case 2:
                    System.out.println("\n📦 All Products:");
                    controller.showAllProducts();
                    break;

                case 3:
                    System.out.println("Exiting... 👋");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 3);

        sc.close();
    }
}

