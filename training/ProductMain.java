package training;

class Product {

    int productId;
    String productName;
    double price;

    Product() {
        System.out.println("Product Created");
    }

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public void displayProduct() {
        System.out.println(productId);
        System.out.println(productName);
        System.out.println(price);
    }
}

public class ProductMain {

    public static void main(String[] args) {

        Product p1 = new Product();

        Product p2 = new Product(101, "Laptop", 50000);

        p2.displayProduct();
    }
}