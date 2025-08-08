public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }



    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Xəta: Çıxarılan məbləği sıfırdan böyük olmalıdır.");
            return;
        }
        double totalAvailable = getCurrentBalance() + overdraftLimit;
        if (amount <= totalAvailable) {
            super.withdraw(amount);
        } else {
            System.out.println("Xəta: Balans və overdraft limiti kifayət etmir.");
        }
    }



}
