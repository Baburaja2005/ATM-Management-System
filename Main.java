
public class Main {

    public static void main(String[] args) {

        SavingsAccount account =
            new SavingsAccount("Rahul", 10000, 1234);

        ATM atm = new ATM(account);

        atm.login();
    }
}
