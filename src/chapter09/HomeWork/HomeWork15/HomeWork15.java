package chapter09.HomeWork.HomeWork15;

public class HomeWork15 {
    public static void main(String[] args){
       AAA obj = new BBB();//向上转型
        AAA b1 = obj;
       System.out.println("obj的运行类型=" + obj.getClass());//bbb
       obj = new CCC();//向上转型
       System.out.println("obj的运行类型=" + obj.getClass());//ccc
       obj = b1;
       System.out.println("obj的运行类型=" + obj.getClass());//bbb
        }
}


class AAA{

}
class BBB extends AAA{

}

class CCC extends BBB{

}