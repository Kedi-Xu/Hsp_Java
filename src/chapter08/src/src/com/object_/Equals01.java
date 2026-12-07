package src.com.object_;

public class Equals01 {
    public static void main(String[] args) {
        A a = new A();
        A b = a;
        A c = b;
        System.out.println(a == c);//true
        System.out.println(b == c);//true
        B bObj = a;
        System.out.println(bObj == c);
        int num1 = 10;
        double num2 = 10.0;
        System.out.println(num1 == num2);
//      基本数据类型，判断值是否相等
//        String类的 equals方法， 把Object的方法重写了，变成比较两个字符串值是否相同
        //equals方法，源码怎么查看

        "hello".equals("abc");
//        Object的equals方法默认就是比较对象的地址是否相同
//        也就是判断两个对象是不是同一个对象
//从源码中可以看到，Integer也重写了Object的equals方法
//变成了判断两个值是否相同


    }
}
class B {

}
class A extends B{

}
