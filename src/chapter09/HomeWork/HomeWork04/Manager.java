package chapter09.HomeWork.HomeWork04;

public class Manager extends Employee {
    private double bonus;
//创建Manager的时候，奖金是不确定的，所以在构造器里不给Bonus
    public Manager(String name, double daysalary, int workday, double grade) {
        super(name, daysalary, workday, grade);
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public void printSalary() {
        System.out.println("经理" + getName()
        + "工资是" + (bonus + getDaysalary() *getWorkday()*getGrade()));
    }
}
