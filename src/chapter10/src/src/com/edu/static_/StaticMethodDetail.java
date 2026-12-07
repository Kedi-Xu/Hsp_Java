package src.com.edu.static_;

public class StaticMethodDetail {
    public static void main(String[] args) {
        D.hi();
        //非静态方法，不能通过类名调用
        //D.say()
    }
}


class D {
    private int n1 = 100;
    private static int n2 = 3000;

    public void say() {

    }

    public static void hi() {//静态方法，类方法


    }

    //静态方法只能访问静态成员
    public static void hello() {
        System.out.println(n2);
        System.out.println(D.n2);
//        System.out.println(this.n2);不能用
        hi();
    }
    //普通成员方法既可以访问非静态成员，也可以访问静态成员
    public void ok(){
        System.out.println(n1 + n2);
        say();
        hello();
        hi();
    }
}