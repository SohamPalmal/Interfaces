interface StockOperation {
    void checkStock();
    void addStock(int quantity);
    void removeStock(int quantity);
}

class Product implements StockOperation {
    int stock;
    Product(int stock) {
        this.stock = stock;
    }
    public void checkStock() {
        System.out.println("Available Stock: " + stock);
    }
    public void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println(quantity + " items added successfully.");
        } else {
            System.out.println("Enter a valid quantity.");
        }
    }

    public void removeStock(int quantity) {
        if (quantity <= stock) {
            stock -= quantity;
            System.out.println(quantity + " items removed successfully.");
            System.out.println("Remaining Stock: " + stock);
        } else {
            System.out.println("Insufficient Stock.");
        }
    }
}

public class StockManagement {
    public static void main(String[] args) {

        StockOperation s = new Product(100);

        s.checkStock();

        s.addStock(50);
        s.checkStock();

        s.removeStock(30);
        s.checkStock();

        s.removeStock(150);

        s.addStock(-10);
    }
}