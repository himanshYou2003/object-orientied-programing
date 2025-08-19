class Product {
    // Instance Variables
    String productName;
    double price;

    // Class Variable
    static int totalProducts = 0;

    // Constructor
    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        totalProducts++; // increase count whenever new product created
    }

    // Instance Method
    void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    // Class Method
    static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }
}
