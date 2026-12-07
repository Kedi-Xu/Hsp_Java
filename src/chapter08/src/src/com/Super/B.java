package src.com.Super;

public class B extends A {

//    public int n1 = 8888;
    public void hi() {
        System.out.println(super.n1
                + " " + super.n2 + " " + super.n3);
    }
    public void cal() {
        System.out.println("B类的cal()方法……");
    }
    public void sum() {
        System.out.println("B类的sum()");

    //    因为子类B没有cal方法，我们有一下三张办法调用
//    ↓找cal方法时，顺序是：1.先找本类，如果有则调用，
//    2.如果没有，则找父类（如果有，并且可以调用，则调用
//    3.如果父类没有，则继续找父类的父类，整个规则就是一样的
//    提示：如果查找方法的过程中，找到了但是不能访问，则报错
//    如果在查找方法的过程中，没有找到，则提示方法不存在
//    cal();
    this.cal();//等价于cal()
//       super.cal();//直接查找父类，跳过本类，其他规则是一样的
//   演示访问属性的规则
//        1，先查找本类，如果有，则调用
        System.out.println(n1);
        System.out.println(this.n1);
        System.out.println(super.n1);//直接调父类
    }


    public void ok() {
        super.test100();
        super.test200();
        super.test300();
    }

    public B() {
        super("jack");
    }
}
