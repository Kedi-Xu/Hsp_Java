package chapter09.HomeWork.HomeWork05;

public class HomeWork05 {
    public static void main(String[] args){
        Scientist scientist = new Scientist(30000);
        scientist.setBonus(9999);
        scientist.printYearSal();

        Teacher teacher = new Teacher(8000);
        teacher.setClassSal(50);
        teacher.setClassDay(200);
        teacher.printYearSal();

        Waiter waiter = new Waiter(3000);
        waiter.printYearSal();
    }
}
