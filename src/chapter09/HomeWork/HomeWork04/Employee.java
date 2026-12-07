package chapter09.HomeWork.HomeWork04;

public class Employee {
    private String name;
    private double daysalary;
    private int workday;
    private double grade;

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDaysalary() {
        return daysalary;
    }

    public void setDaysalary(double daysalary) {
        this.daysalary = daysalary;
    }

    public int getWorkday() {
        return workday;
    }

    public void setWorkday(int workday) {
        this.workday = workday;
    }

    public Employee(String name, double daysalary, int workday,double grade) {
        this.name = name;
        this.daysalary = daysalary;
        this.workday = workday;
        this.grade = grade;
    }

    public void printSalary(){
        System.out.println(name + "salary=" + daysalary * workday *grade);
    }
}
