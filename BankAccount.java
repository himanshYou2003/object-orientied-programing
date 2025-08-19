class BankAccount {
    public int accountNumber;       // public
    protected String accountHolder; // protected
    private double balance;         // private

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Public Methods for balance
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (balance >= amount)
            balance -= amount;
        else
            System.out.println("Insufficient Balance!");
    }
}

// Subclass
class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(int accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);  // public
        System.out.println("Account Holder: " + accountHolder);  // protected
        System.out.println("Balance: " + getBalance());          // private via getter
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
