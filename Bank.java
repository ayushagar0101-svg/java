
class BankAccount {
    
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

   
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }


    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid or insufficient funds.");
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Aarav", 1000.0);

        System.out.println("Account Holder: " + account.getAccountHolder());
        account.deposit(500.0);
        account.withdraw(2000.0); // Rejected by validation logic
        System.out.println("Current Balance: " + account.getBalance());
    }
}
