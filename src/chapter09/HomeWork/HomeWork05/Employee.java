package chapter09.HomeWork.HomeWork05;

public class Employee {
    private double salary;

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee(double salary) {
        this.salary = salary;
    }

    public void printYearSal(){
        System.out.println("全年工资=" + salary*12);
    }
}
