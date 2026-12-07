package chapter09.HomeWork.HomeWork08;

public class Homework08 {
    public static void main(String[] args) {
//        CheckingAccount checkingAccount = new CheckingAccount(9000);
//        checkingAccount.deposit(200);
//        checkingAccount.withdraw(80);
//        System.out.println(checkingAccount.getBalance());
//
        SavingAccount savingAccount = new SavingAccount(1000);
        savingAccount.deposit(100);
        savingAccount.deposit(100);
        savingAccount.deposit(100);
        savingAccount.deposit(100);
        savingAccount.earnMonthlyInterest();
        System.out.println(savingAccount.getBalance());
    }
}
