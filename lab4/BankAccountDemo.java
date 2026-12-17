package lab4;

public class BankAccountDemo {

    public static void main(String[] args) {
        // สร้าง Object bank account 3 คน
        BankAccount Account1 = new BankAccount("664-259-024", "อาย", 1000);
        BankAccount Account2 = new BankAccount("664-259-000", "อาย2", 500);
        BankAccount Account3 = new BankAccount("664-259-001", "อาย3", 2000);

        // คนที่ 1: ฝากเงิน เช็คยอด
        System.out.println("----------------------------------------");
        System.out.println("เลขที่บัญชี: " + Account1.getAccountId());
        System.out.println("ชื่อบัญชี: " + Account1.getAccountName());
        System.out.println("ยอดเงินเริ่มต้น: " + Account1.getBalance() + " บาท");
        Account1.deposit(500);
        System.out.println("ฝาก 500 บาท คงเหลือ: " + Account1.getBalance() + " บาท");

        // คนที่ 2: ถอนเงิน เช็คยอด
        System.out.println("----------------------------------------");
        System.out.println("เลขที่บัญชี: " + Account2.getAccountId());
        System.out.println("ชื่อบัญชี: " + Account2.getAccountName());
        System.out.println("ยอดเงินเริ่มต้น: " + Account2.getBalance() + " บาท");
        Account2.withdraw(200);
        System.out.println("ถอน 200 บาท คงเหลือ: " + Account2.getBalance() + " บาท");

        // ที่ 3: ฝาก-ถอน เช็คยอด
        System.out.println("----------------------------------------");
        System.out.println("เลขที่บัญชี: " + Account3.getAccountId());
        System.out.println("ชื่อบัญชี: " + Account3.getAccountName());
        System.out.println("ยอดเงินเริ่มต้น: " + Account3.getBalance() + " บาท");
        Account3.deposit(1000);
        System.out.println("ฝาก 1,000 บาท คงเหลือ: " + Account3.getBalance() + " บาท");
        System.out.println("พยายามถอน 5,000 บาท");
        Account3.withdraw(5000);
        System.out.println("ยอดเงินคงเหลือ: " + Account3.getBalance() + " บาท");
    }
}