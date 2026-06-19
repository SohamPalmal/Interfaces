public class ATM {
    public static void main(String[] args) {
        AtmOperation a = new Accounts(10000);

        a.checkBalance();
        a.deposite(12345.6);
        a.checkBalance();
        a.withdraw(234.45);
        a.withdraw(965867586);
        a.deposite(-123545);
    }
}

interface AtmOperation {
    void checkBalance();
    void deposite(double amt);
    void withdraw(double amt);
}

class Accounts implements AtmOperation {
    double balance;

    Accounts(double balance) {
        this.balance = balance;
    }

    public void checkBalance() {
        System.out.println("Available Balance: " + balance);
    }

    public void deposite(double amt) {
        if (amt > 0) {
            balance += amt;
            System.out.println("Deposit Done");
        } else {
            System.out.println("Enter a valid amount");
        }
    }

    public void withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            System.out.println("Withdraw amount: " + amt);
            System.out.println("Available Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}