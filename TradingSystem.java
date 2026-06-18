interface TradingOperation {
    void buyStock(int quantity);
    void sellStock(int quantity);
    void checkHoldings();
}

class TradingAccount implements TradingOperation {

    int shares;

    TradingAccount(int shares) {
        this.shares = shares;
    }

    public void checkHoldings() {
        System.out.println("Available Shares: " + shares);
    }

    public void buyStock(int quantity) {
        if (quantity > 0) {
            shares += quantity;
            System.out.println(quantity + " shares purchased successfully.");
        } else {
            System.out.println("Enter a valid quantity.");
        }
    }

    public void sellStock(int quantity) {
        if (quantity > 0 && quantity <= shares) {
            shares -= quantity;
            System.out.println(quantity + " shares sold successfully.");
            System.out.println("Remaining Shares: " + shares);
        } else {
            System.out.println("Insufficient shares to sell.");
        }
    }
}

public class TradingSystem {
    public static void main(String[] args) {

        TradingOperation t = new TradingAccount(100);

        t.checkHoldings();

        t.buyStock(50);
        t.checkHoldings();

        t.sellStock(30);
        t.checkHoldings();

        t.sellStock(200);

        t.buyStock(-10);
    }
}