package chapter09.HomeWork.HomeWork08;

public class SavingAccount extends BankAccount {
    private double rate = 0.01;
    private int count = 3;

    public void earnMonthlyInterest(){//每个月初统计上个月德力西，同时count=3
        count = 3;
        super.deposit(getBalance() * rate);
    }

    @Override
    public void deposit(double amount) {
//        判断是否还有免手续费的机会
        if(count > 0) {
            super.deposit(amount);
        }else{
            super.deposit(amount - 1);
        }
        count--;//减去一次
    }

    @Override
    public void withdraw(double amount) {
        if(count > 0) {
            super.deposit(amount);
        }else{
            super.deposit(amount + 1);
        }
        count--;
    }

    public SavingAccount(double initialBalance) {
        super(initialBalance);
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }


}
