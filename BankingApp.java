// BankingApp.java
import java.util.Scanner;

public class BankingApp {
    private static Account[] accounts = new Account[10];
    private static int accountCount = 0;
    private static int nextAccountNumber = 1001;
    private static Scanner scanner = new Scanner(System.in);

    // Find index of account by account number, return -1 if not found
    private static int findAccountIndexByNumber(int accNo) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == accNo) return i;
        }
        return -1;
    }

    private static void ensureCapacity() {
        if (accountCount >= accounts.length) {
            Account[] newArr = new Account[accounts.length * 2];
            System.arraycopy(accounts, 0, newArr, 0, accounts.length);
            accounts = newArr;
        }
    }

    private static void createAccount() {
        System.out.println("Enter account holder name:");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty. Aborting.");
            return;
        }

        double initialDeposit = 0.0;
        System.out.println("Enter initial deposit amount:");
        try {
            initialDeposit = Double.parseDouble(scanner.nextLine().trim());
            if (initialDeposit < 0) {
                System.out.println("Initial deposit cannot be negative. Aborting.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Aborting.");
            return;
        }

        System.out.println("Enter email address:");
        String email = scanner.nextLine().trim();

        System.out.println("Enter phone number:");
        String phone = scanner.nextLine().trim();

        ensureCapacity();
        Account acc = new Account(nextAccountNumber++, name, initialDeposit, email, phone);
        accounts[accountCount++] = acc;

        System.out.println("Account created successfully with Account Number: " + acc.getAccountNumber());
    }

    private static void performDeposit() {
        System.out.println("Enter account number:");
        int accNo;
        try {
            accNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }
        int idx = findAccountIndexByNumber(accNo);
        if (idx == -1) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("Enter amount to deposit:");
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            if (accounts[idx].deposit(amount)) {
                System.out.println("Deposit successful. New balance: " + accounts[idx].getBalance());
            } else {
                System.out.println("Invalid deposit amount. Must be positive.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private static void performWithdrawal() {
        System.out.println("Enter account number:");
        int accNo;
        try {
            accNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }
        int idx = findAccountIndexByNumber(accNo);
        if (idx == -1) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("Enter amount to withdraw:");
        try {
            double amount = Double.parseDouble(scanner.nextLine().trim());
            if (accounts[idx].withdraw(amount)) {
                System.out.println("Withdrawal successful. New balance: " + accounts[idx].getBalance());
            } else {
                System.out.println("Withdrawal failed. Check amount (positive) and sufficient balance.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    private static void showAccountDetails() {
        System.out.println("Enter account number:");
        int accNo;
        try {
            accNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }
        int idx = findAccountIndexByNumber(accNo);
        if (idx == -1) {
            System.out.println("Account not found.");
            return;
        }
        accounts[idx].displayAccountDetails();
    }

    private static void updateContact() {
        System.out.println("Enter account number:");
        int accNo;
        try {
            accNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid account number.");
            return;
        }
        int idx = findAccountIndexByNumber(accNo);
        if (idx == -1) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("Enter new email (leave blank to keep current):");
        String email = scanner.nextLine().trim();
        System.out.println("Enter new phone number (leave blank to keep current):");
        String phone = scanner.nextLine().trim();

        accounts[idx].updateContactDetails(email.isEmpty() ? null : email,
        phone.isEmpty() ? null : phone);
        System.out.println("Contact details updated.");
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\nWelcome to the Banking Application!");
            System.out.println("1. Create a new account");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. View account details");
            System.out.println("5. Update contact details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": createAccount(); break;
                case "2": performDeposit(); break;
                case "3": performWithdrawal(); break;
                case "4": showAccountDetails(); break;
                case "5": updateContact(); break;
                case "6":
                    System.out.println("Thank you for using the Banking Application. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1-6.");
            }
        }
    }

    public static void main(String[] args) {
        mainMenu();
    }
}
