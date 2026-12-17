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
        balance += amount;// ฝากเงิน + = ยอด
    }

    public void withdraw(double amount) { // ถอนเงิน
        if (balance >= amount) { // เช็คว่ายอดเงินในบัญชี มากกว่าหรือเท่ากับจำนวนที่จะถอน
            balance -= amount; // ถ้าพอจะหักเงินออก
        } else {
            System.out.println("ยอดเงินไม่เพียงพอ");
        }
    }

    public double getBalance() {
        return balance; // return ยอดเงิน
    }

    public String getAccountName() {
        return accountName; // return แสดงชื่อ
    }

    public String getAccountId() {
        return accountId; // return เลขที่บัญชี
    }
}
