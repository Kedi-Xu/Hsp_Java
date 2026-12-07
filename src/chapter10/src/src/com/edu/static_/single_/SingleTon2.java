package src.com.edu.static_.single_;

//演示懒汉式单例模式
public class SingleTon2 {
    public static void main(String[] args) {
        System.out.println(Cat.n1);
        Cat instance = Cat.getInstance();
        System.out.println(instance);
    }
}

//程序运行过程中只能创建一个cat对象
class Cat {
    private String name;
    public static int n1 = 999;
    private static Cat cat;

    //    1.将构造器私有化
//    2.定义一个静态属性
//    3.提供一个public的static方法，可以返回一个Cat对象
    private Cat(String name) {
        System.out.println("构造器被调用");
        this.name = name;
    }

    public static Cat getInstance() {
        if (cat == null) {//如果还没有创建Cat对象
            cat = new Cat("小白");
        }
        return cat;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                '}';
    }
}