package chapter09.HomeWork.HomeWork04;

public class HomeWork04 {
    public static void main(String[] args){
        Manager manager = new Manager("Tony", 10000, 20, 1.2);
    manager.setBonus(100000);
    manager.printSalary();


        Worker worker = new Worker("Peter", 200, 30, 1.1);
        worker.printSalary();
    }



}
