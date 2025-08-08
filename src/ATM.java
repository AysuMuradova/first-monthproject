import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        IBankAccount[] accounts = new IBankAccount[10];

        accounts[0] = new BankAccount("5258555",1000.2);
        accounts[1] = new CheckingAccount("6581827",5000.8,500);
        accounts[2] = new SavingsAccount("7588642",456,0.05);

        System.out.println("Xoş gəlmisiniz!");

        System.out.print("Zəhmət olmasa hesab nömrənizi daxil edin: ");

        String enteredAccountNumber = scanner.nextLine();

        IBankAccount currentAccount = null;

       for (IBankAccount account : accounts) {
           if (account !=null && account.getAccountNumber().equals(enteredAccountNumber)){
               currentAccount=account;
               break;
           }
       }

        if (currentAccount == null) {
            System.out.println("Xəta: Belə bir hesab nömrəsi tapılmadı.");
            scanner.close();
            return;
        }

        int choice;
        do {

            System.out.println("\n=== MENYU ===");
            System.out.println("1. Balansı göstər");
            System.out.println("2. Pul yatır");
            System.out.println("3. Pul çıxar");
            System.out.println("4. Çıxış");
            System.out.print("Seçiminizi daxil edin: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    currentAccount.displayBalance();
                    break;

                case 2:
                    System.out.print("Yatırılacaq məbləğ: ");
                    double depositAmount = scanner.nextDouble();
                    currentAccount.deposit(depositAmount);
                    System.out.println("Əməliyyat uğurla tamamlandı.");
                    break;

                case 3:
                    System.out.print("Çıxarılacaq məbləğ: ");
                    double withdrawAmount = scanner.nextDouble();
                    currentAccount.withdraw(withdrawAmount);

                    break;

                case 4:
                    System.out.println("Təşəkkür edirik!");
                    break;
                default:
                    System.out.println("Yanlış seçim, yenidən cəhd edin.");
            }
        }
        while (choice != 4);

        scanner.close();

            }


        }

