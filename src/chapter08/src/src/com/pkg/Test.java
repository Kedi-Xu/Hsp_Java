package src.com.pkg;

import com.modifier.A;

public class Test {
    public static void main(String[] args){
    A a = new A();
//    在不同包下，可以访问public修饰的属性或方法
//    不能访问protected 默认 private
    System.out.println(a.n1);
    a.m1();
    
    }
}
