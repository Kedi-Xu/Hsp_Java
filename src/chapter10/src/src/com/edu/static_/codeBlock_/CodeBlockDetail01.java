package src.com.edu.static_.codeBlock_;

public class CodeBlockDetail01 {
        public static void main(String[] args){
//            类被加载的情况举例
//       1.创建对象实例（new）时
//            AA aa = new AA();

//        2.创建子类对象实例，父类也会被加载，而且父类先被加载
//            AA aa2 = new AA();
//            3.使用类的静态成员时（静态属性，静态方法）
//            System.out.println(Cat.n1);
//            static代码块是在类加载时执行的，而且只有一次
//            DD dd = new DD();
//            DD dd1 = new DD();
            System.out.println(DD.n1);//静态代码块会执行
        }
}

class DD{
    public static int n1 = 9999 ;
    static{
        System.out.println("DD 的静态代码1被执行");
    }
//普通代码块：在new时被调用，而且每创建一个对象，就调用一次
//    可以这样简单理解：普通代码块时构造器的补充，构造器调用他才调用
    {
        System.out.println("DD 的普通代码块被执行");
    }
}

class Animal{
   static{
        System.out.println("Animal 的静态代码1被执行");
    }
}
class Cat extends Animal{
    public static int n1 = 999;
    static{
        System.out.println("Cat 的静态代码1被执行");
    }
}

class BB{
    static{
        System.out.println("BB 的静态代码1被执行");
    }
}

class AA extends BB{
//    静态代码块
    static{
        System.out.println("AA 的静态代码1被执行");
}
}