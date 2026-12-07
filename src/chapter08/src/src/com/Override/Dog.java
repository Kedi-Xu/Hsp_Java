package src.com.Override;

public class Dog extends Animal {
//    1.因为do是animal的子类
//    2.Dog的cry方法和ahimal的cry定义形式一样（名称，返回类型，参数）
//    3.这时我们说Dog的Cry方法 重写了Animal的Cry方法
    public void cry() {
        System.out.println("小狗汪汪叫");
    }
}
