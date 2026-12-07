package src.com.poly_.detail;

public class PolyDetail {
    public static void main(String[] args){
    //向上转型：父类的引用指向子类的对象
    Animal animal = new Cat();

//最终运行效果看子类（运行类型）的具体实现，即调用方法时，先从子类开始查找方法
//        然后调用，规则和前面讲的方法调用一致
    animal.eat();
    animal.run();
    animal.show();
    animal.sleep();

//多态的向下转型
//        想要调用Cat的catchMouse方法
        //cat的编译类型 Cat，运行类型 Cat
        Cat cat = (Cat) animal;
        cat.catchMouse();

    }

}
