package chapter09.HomeWork.HomeWork08;

public class CheckingAccount extends BankAccount {
    public CheckingAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void deposit(double amount) {
        System.out.println("每次存款收取1美元手续费");
        super.deposit(amount - 1);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("每次存款收取1美元手续费");
        super.withdraw(amount  + 1);

    }
}
