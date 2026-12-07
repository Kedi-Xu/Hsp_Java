package src.com.edu.static_;

public class ChileGame {
    public static void main(String[] args) {
        int count = 0;
        Child child1 = new Child("Wanda");
        child1.join();
//        count++;
        child1.count++;

        Child child2 = new Child("Peter");
        child2.join();
//        count++;
        child2.count++;

        Child child3 = new Child("Silver");

        child3.join();
//        count++;
        child3.count++;
//类变量可以通过类名来访问
        System.out.println("共有" + Child.count + "个小孩加入了游戏");

    }
}


class Child {
    private String name;
    //定义一个变量count，是一个类变量（静态变量）static 静态
    //该变量最大的特点就是会被Child类的所有对象实例共享
    public static int count = 0;

    public Child(String name) {
        this.name = name;
    }

    public void join() {
        System.out.println(name + "加入了游戏");
    }
}