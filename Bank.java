
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}


class Transaction {
    private LocalDateTime date;
    private String type;
    private double amount;
    private double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.date = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public String toString() {
        return date.format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))
            + " | " + type
            + " | Amount: " + amount
            + " | Balance: " + balanceAfter;
    }
}


abstract class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    private List<Transaction> history = new ArrayList<>();

    public Account(String accountNumber, String holderName,
                   double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()
                || holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid account details");
        }

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid initial balance");
        }

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;

        if (balance > 0) {
            addTransaction("OPENING DEPOSIT", balance);
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    protected abstract boolean canWithdraw(double amount);

    protected void addTransaction(String type, double amount) {
        history.add(new Transaction(type, amount, balance));
    }

    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }

    private void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero");
        }
    }

    public void deposit(double amount) {
        validateAmount(amount);

        balance += amount;
        addTransaction("DEPOSIT", amount);
    }

    public void withdraw(double amount)
            throws InsufficientFundsException {

        validateAmount(amount);

        if (!canWithdraw(amount)) {
            throw new InsufficientFundsException(
                "Insufficient funds!");
        }

        balance -= amount;
        addTransaction("WITHDRAWAL", amount);
    }

    public static void transfer(Account from, Account to, double amount)
            throws InsufficientFundsException {

        if (from == null || to == null || from == to) {
            throw new IllegalArgumentException("Invalid accounts");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid transfer amount");
        }

        
        if (!from.canWithdraw(amount)) {
            throw new InsufficientFundsException(
                "Transfer failed: Insufficient funds!");
        }

        
        from.balance -= amount;
        to.balance += amount;

        from.addTransaction("TRANSFER OUT", amount);
        to.addTransaction("TRANSFER IN", amount);
    }

    public void printStatement() {
        System.out.println("\n===== ACCOUNT STATEMENT =====");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Current Balance: " + balance);

        System.out.println("\nDate | Type | Amount | Balance");

        for (Transaction t : history) {
            System.out.println(t);
        }

        System.out.println("=============================");
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}


class SavingsAccount extends Account {
    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(String number, String name,
                          double balance, double minimumBalance,
                          double interestRate) {

        super(number, name, balance);

        if (!Double.isFinite(minimumBalance)
                || minimumBalance < 0
                || balance < minimumBalance) {
            throw new IllegalArgumentException(
                "Invalid minimum balance");
        }

        if (!Double.isFinite(interestRate) || interestRate < 0) {
            throw new IllegalArgumentException(
                "Invalid interest rate");
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance() - amount >= minimumBalance;
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;

        if (interest > 0) {
            deposit(interest);
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Savings Account");
        System.out.println("Minimum Balance: " + minimumBalance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}


class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String number, String name,
                          double balance, double overdraftLimit) {

        super(number, name, balance);

        if (!Double.isFinite(overdraftLimit)
                || overdraftLimit < 0) {
            throw new IllegalArgumentException(
                "Invalid overdraft limit");
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance() - amount >= -overdraftLimit;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Current Account");
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}


public class Bank {

    static Scanner sc = new Scanner(System.in);

    static Map<String, Account> accounts = new HashMap<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== BANK ACCOUNT SYSTEM =====");
            System.out.println("1. Open Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Print Statement");
            System.out.println("6. Display Account Details");
            System.out.println("7. Add Savings Interest");
            System.out.println("8. Exit");

            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        openAccount();
                        break;

                    case 2:
                        deposit();
                        break;

                    case 3:
                        withdraw();
                        break;

                    case 4:
                        transfer();
                        break;

                    case 5:
                        statement();
                        break;

                    case 6:
                        displayAccount();
                        break;

                    case 7:
                        addInterest();
                        break;

                    case 8:
                        System.out.println("Thank you for using our bank!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numbers.");

            } catch (InsufficientFundsException |
                     IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    static Account findAccount(String number) {
        Account account = accounts.get(number);

        if (account == null) {
            throw new IllegalArgumentException("Account not found!");
        }

        return account;
    }

    static void openAccount() {

        System.out.println("\n1. Savings Account");
        System.out.println("2. Current Account");

        System.out.print("Choose account type: ");
        int type = Integer.parseInt(sc.nextLine());

        System.out.print("Enter account number: ");
        String number = sc.nextLine();

        if (accounts.containsKey(number)) {
            throw new IllegalArgumentException(
                "Account already exists!");
        }

        System.out.print("Enter holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = Double.parseDouble(sc.nextLine());

        Account account;

        if (type == 1) {

            System.out.print("Enter minimum balance: ");
            double minimum = Double.parseDouble(sc.nextLine());

            System.out.print("Enter interest rate: ");
            double interest = Double.parseDouble(sc.nextLine());

            account = new SavingsAccount(
                number, name, balance, minimum, interest);

        } else if (type == 2) {

            System.out.print("Enter overdraft limit: ");
            double overdraft = Double.parseDouble(sc.nextLine());

            account = new CurrentAccount(
                number, name, balance, overdraft);

        } else {
            throw new IllegalArgumentException("Invalid account type!");
        }

        accounts.put(number, account);

        System.out.println("Account created successfully!");
    }

    static void deposit() {

        System.out.print("Enter account number: ");
        Account account = findAccount(sc.nextLine());

        System.out.print("Enter amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        account.deposit(amount);

        System.out.println("Deposit successful!");
        System.out.println("Balance: " + account.getBalance());
    }

    static void withdraw() throws InsufficientFundsException {

        System.out.print("Enter account number: ");
        Account account = findAccount(sc.nextLine());

        System.out.print("Enter amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        account.withdraw(amount);

        System.out.println("Withdrawal successful!");
        System.out.println("Balance: " + account.getBalance());
    }

    static void transfer() throws InsufficientFundsException {

        System.out.print("Enter sender account number: ");
        Account from = findAccount(sc.nextLine());

        System.out.print("Enter receiver account number: ");
        Account to = findAccount(sc.nextLine());

        System.out.print("Enter transfer amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        Account.transfer(from, to, amount);

        System.out.println("Transfer successful!");
        System.out.println("Sender Balance: " + from.getBalance());
        System.out.println("Receiver Balance: " + to.getBalance());
    }

    static void statement() {

        System.out.print("Enter account number: ");
        Account account = findAccount(sc.nextLine());

        account.printStatement();
    }

    static void displayAccount() {

        System.out.print("Enter account number: ");
        Account account = findAccount(sc.nextLine());

        account.display();
    }

    static void addInterest() {

        System.out.print("Enter account number: ");
        Account account = findAccount(sc.nextLine());

        if (account instanceof SavingsAccount) {
            ((SavingsAccount) account).addInterest();

            System.out.println("Interest added successfully!");
            System.out.println("New Balance: " + account.getBalance());

        } else {
            System.out.println(
                "Interest is available only for Savings Accounts.");
        }
    }
}
