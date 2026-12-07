package src.com.edu.static_;

public class StaticMethod {
    public static void main(String[] args){
        Stu stu1 = new Stu("Peter");
        stu1.payFee(200);
        Stu stu2 = new Stu("Wang");
        stu2.payFee(1100);

        //输出当前收到的总学费
        Stu.showFee();

    }
}



class Stu{
    private String name;
//    定义一个静态变量，累计学生的学费
    private static double fee = 0;

    public Stu(String name) {
        this.name = name;
    }
//    1.当方法使用了static修饰，该方法就是一个静态方法
//    2.静态方法就可以访问静态属性/变量
    public static void payFee(double fee){
        Stu.fee += fee;//累积到
    }
    public static void showFee(){
        System.out.println("总学费是"+ Stu.fee);
    }
}