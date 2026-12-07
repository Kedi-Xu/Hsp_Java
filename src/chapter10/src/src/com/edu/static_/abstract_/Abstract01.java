package src.com.edu.static_.abstract_;

public class Abstract01 {
    public static void main(String[] args){
        }
}

abstract class Animal{
    private String name;

    public Animal(String name) {
        this.name = name;
    }
//    即，父类方法不确定性的问题
//    考虑将该方法设计成抽象方法
//    抽象方法就是没有实现的方法，没有实现的方法就是没有方法体的方法
//    当一个类中存在抽象方法是，需要把该类声明为抽象类
//    一般来说，抽象类会被继承，由子类实现
//    public void eat(){
//        System.out.println("这是一个动物，但是不知道吃什么");
//    }
    public abstract void eat();

}