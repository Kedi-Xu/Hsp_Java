package chapter09.HomeWork.HomeWork05;

public class Teacher extends Employee {
    private double classSal;
    private int classDay;

    public int getClassDay() {
        return classDay;
    }

    public void setClassDay(int classDay) {
        this.classDay = classDay;
    }

    public double getClassSal() {
        return classSal;
    }

    public void setClassSal(double classSal) {
        this.classSal = classSal;
    }

    public Teacher(double salary) {
        super(salary);
    }

    @Override
    public void printYearSal() {
        System.out.println("教师的全年工资是" + (classSal * classDay + getSalary() * 12));
    }
}
