public class SavingsAccount extends BankAccount {

    double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;

    }

    public void addInterest() {


        double interestAmount = (getCurrentBalance() * interestRate);

        deposit(interestAmount);

        System.out.printf("Faiz əlavə edildi: %.2f AZN. Yeni balans: %.2f AZN\n",
                interestAmount, getCurrentBalance());


    }


}
