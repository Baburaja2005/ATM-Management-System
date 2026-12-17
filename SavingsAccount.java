
class SavingsAccount extends Account {

    SavingsAccount(String name, double balance, int pin) {
        super(name, balance, pin);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        }
        else if (amount <= getBalance()) {
            deductBalance(amount);
            System.out.println("Withdrawal Successful!");
        }
        else {
            System.out.println("Insufficient Balance!");
        }
    }
}
