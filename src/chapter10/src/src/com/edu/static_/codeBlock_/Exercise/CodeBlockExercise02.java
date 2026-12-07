package src.com.edu.static_.codeBlock_.Exercise;

public class CodeBlockExercise02 {
    public static void main(String str[]) {

        Test a = new Test();  //无参构造器

    }

}

class Sample {

    Sample(String s) {
        System.out.println(s);//1."静态成员sam初始化"  3.sam1成员初始化
    }

    Sample() {
        System.out.println("Sample默认构造函数被调用");
    }

}


class Test {

    Sample sam1 = new Sample("sam1成员初始化");//

    static Sample sam = new Sample("静态成员sam初始化");


    static {
        System.out.println("static执行");//2.

        if (sam == null) {
            System.out.println("sam is null");
        }
    }


    Test() {
//        普通代码块和普通属性初始化
        System.out.println("Test默认构造函数被调用");//4
    }


}