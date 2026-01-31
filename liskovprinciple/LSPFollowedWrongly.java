package liskovprinciple;

import java.util.List;
import java.util.ArrayList;

interface Account {
    void withdrawal(double amount);
    void deposit(double amount);
}

class SavingAccount implements Account{
    private double balance;

    public SavingAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount + " in Savings Account. New Balance: " + balance);
    }

    @Override
    public void withdrawal(double amount){
        if(balance>=amount){
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " from Savings Account. New Balance: " + balance);
        }
        else{
            System.out.println("Insufficient balance");
        }

    }

}

class CurrentAccount implements Account{
    private double balance;

    public CurrentAccount(){
        balance = 0;
    }

    @Override
    public void withdrawal(double amount) {
        // TODO Auto-generated method stub

        if(balance>=amount){
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " from Current Account. New Balance: " + balance);

        }
        else{
            System.out.println("Insufficient balance");
        }
    }

    @Override
    public void deposit(double amount) {
        // TODO Auto-generated method stub

        balance += amount;
        System.out.println("Deposit: " + amount + " in Current Account. New Balance: " + balance);
        
    }
}

class FixedDepositAccount implements Account{
    private double balance;

    public FixedDepositAccount(){
        balance = 0;
    }

    @Override
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposit: " + amount + " in FixedDeposit Account. New Balance: " + balance);
    }

    @Override
    public void withdrawal(double amount){
        throw new UnsupportedOperationException("Withdrawal not allowed in Fixed Term Account!");
    }
}

class BankClient {
    private final List<Account> accounts;

    public BankClient(List<Account> accounts) {
        this.accounts = accounts;
    }

    public void processTransactions() {
        for (Account acc : accounts) {
            acc.deposit(1000);

            // Checking account type explicitly
            if (acc instanceof FixedDepositAccount) {
                System.out.println("Skipping withdrawal for Fixed Term Account.");
            } else {
                try {
                    acc.withdrawal(500);
                } catch (UnsupportedOperationException e) {
                    System.out.println("Exception: " + e.getMessage());
                }
            }
        }
    }
}

public class LSPFollowedWrongly {
    public static void main(String[] args) {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new SavingAccount());
        accounts.add(new CurrentAccount());
        accounts.add(new FixedDepositAccount());

        BankClient client = new BankClient(accounts);
        client.processTransactions();
    }
}