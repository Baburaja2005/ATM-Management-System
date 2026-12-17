
import java.util.Scanner;

class ATM {

    private SavingsAccount account;
    private Transaction transaction;
    private Scanner sc;

    ATM(SavingsAccount account) {
        this.account = account;
        this.transaction = new Transaction();
        this.sc = new Scanner(System.in);
    }

    public void login() {

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter ATM PIN: ");
            int enteredPin = sc.nextInt();

            if (account.verifyPin(enteredPin)) {
                System.out.println("Login Successful!");
                menu();
                return;
            }

            attempts++;
            System.out.println("Incorrect PIN!");
        }

        System.out.println("Account Access Blocked!");
    }

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Balance: Rs. " + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    double withdraw = sc.nextDouble();

                    double oldBalance = account.getBalance();

                    account.withdraw(withdraw);

                    if (withdraw > 0 && withdraw <= oldBalance) {
                        transaction.addTransaction(
                            "Withdraw: Rs. " + withdraw
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter Amount: ");
                    double deposit = sc.nextDouble();

                    if (deposit > 0) {
                        account.deposit(deposit);
                        transaction.addTransaction(
                            "Deposit: Rs. " + deposit
                        );
                    } else {
                        account.deposit(deposit);
                    }
                    break;

                case 4:
                    System.out.print("Enter Old PIN: ");
                    int oldPin = sc.nextInt();

                    if (account.verifyPin(oldPin)) {
                        System.out.print("Enter New PIN: ");
                        int newPin = sc.nextInt();

                        account.changePin(newPin);
                        System.out.println("PIN Changed Successfully!");
                    } else {
                        System.out.println("Incorrect Old PIN!");
                    }
                    break;

                case 5:
                    transaction.showHistory();
                    break;

                case 6:
                    System.out.println("Thank You For Using ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }
}
