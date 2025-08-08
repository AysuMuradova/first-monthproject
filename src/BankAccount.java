public class BankAccount implements IBankAccount {

    private String accountNumber;
    private double balance;


    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    @Override
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getCurrentBalance() {
        return balance;
    }

    @Override
    public void displayBalance() {
        System.out.printf("Hesab Nömrəsi: %s\n", accountNumber);
        System.out.printf("Cari Balans: %.2f AZN\n", balance);
    }


    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Xəta: Çıxarma məbləği sıfırdan böyük olmalıdır.");
            return;
        }
        if (balance >= amount) {
            balance -= amount;
            System.out.printf("%.2f AZN çıxarıldı. Yeni balans: %.2f AZN\n", amount, balance);
        } else {
            System.out.println("Xəta: Balansda kifayət qədər pul yoxdur.");
        }
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Xəta: Yatırılacaq məbləğ sıfırdan böyük olmalıdır.");
            return;
        }
        balance += amount;
        System.out.printf("%.2f AZN yatırıldı. Yeni balans: %.2f AZN\n", amount, balance);
    }






}
