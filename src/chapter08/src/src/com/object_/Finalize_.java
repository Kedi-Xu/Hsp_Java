package src.com.object_;

public class Finalize_ {
    public static void main(String[] args){
        Car bmw = new Car("宝马");
        bmw = null;//这时car对象就是一个垃圾垃圾回收器就会回收
        // 在销毁对象前，会调用该对象的finalize方法
//        这时，程序员就可以在finalize方法中，写自己的业务逻辑代码
//    如果程序员不重写，那么就会调用Object类的finalize，即默认处理
//        如果程序员重写，就可以实现自己的逻辑
        System.gc();//主动调用垃圾回收器
        System.out.println("程序退出了");
    }
}


class Car{
    private String name;

    public Car(String name) {
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("我们销毁汽车" + name);
    }
}