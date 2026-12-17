
abstract class Account {

    private String accountHolder;
    private double balance;
    private int pin;

    Account(String accountHolder, double balance, int pin) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean verifyPin(int enteredPin) {
        return pin == enteredPin;
    }

    public void changePin(int newPin) {
        pin = newPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    protected void deductBalance(double amount) {
        balance -= amount;
    }

    public abstract void withdraw(double amount);
}
