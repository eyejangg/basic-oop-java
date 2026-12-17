package lab4;

public class BankAccount {
    private String accountId;
    private String accountName;
    private double balance;

    // 1. Constructor
    public BankAccount(String accountId, String accountName, double balance) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.balance = balance;
    }

    // Method
    public void deposit(double amount) {
        balance += amount;// ฝากเงิน
    }

    public void withdraw(double amount) { // ถอนเงิน

    }

    public void getBalance() {
        return  balance // เรียกกลับไปหา balance จะได้รู้ยอดเงิน
    }
}
