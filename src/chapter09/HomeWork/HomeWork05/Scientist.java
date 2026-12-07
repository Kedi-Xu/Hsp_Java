package chapter09.HomeWork.HomeWork05;

public class Scientist extends Employee {
    private double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public Scientist(double salary) {
        super(salary);
    }

    @Override
    public void printYearSal() {
        System.out.println("科学家的全年工资=" + (bonus + getSalary() * 12));
    }
}
