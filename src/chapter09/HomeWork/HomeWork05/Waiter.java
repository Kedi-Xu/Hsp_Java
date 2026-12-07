package chapter09.HomeWork.HomeWork05;

public class Waiter extends Employee {
    public Waiter(double salary) {
        super(salary);
    }

    @Override
    public void printYearSal() {
        System.out.println("服务生的工资是");
        super.printYearSal();
    }
}
