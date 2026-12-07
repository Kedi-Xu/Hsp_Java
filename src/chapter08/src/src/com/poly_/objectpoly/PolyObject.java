package src.com.poly_.objectpoly;

public class PolyObject {
    public static void main(String[] args){
    //体验对象多态特点
//animal 编译类型就是Animal，运行类型Dog
        Animal animal = new Dog();
        //运行时，执行到该行时，animal的运行类型是dog
        animal.cry();

        animal = new Cat();
        animal.cry();
    }
}
