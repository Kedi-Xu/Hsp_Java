package chapter09.HomeWork.HomeWork11;

public class HomeWork11 {

    public static void main(String[] args){
    //向上转型：父类引用指向子类对象
    Person p = new Student();
    //编译器只认编译类型，p只能调用run和eat方法，但是运行找的又是student（运行类型）的run
    p.run();

    //向下转型：把指向子类对象的父类引用，转成指向子类对象的子类引用
    Student s = (Student)p;
    //此时就可以调用子类所有方法
        s.run();
        s.study();
        s.eat();
//        动态绑定，运行的时候走student的类型。子类没有的就去调父类


    }
}
