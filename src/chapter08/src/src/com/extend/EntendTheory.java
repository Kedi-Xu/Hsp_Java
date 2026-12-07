package src.com.extend;

public class EntendTheory {
    public static void main(String[] args) {
        Son son = new Son();//内存的布局
//      查找：1.首先看子类是否有该属性
//        2.如果子类有这个属性，并且可以访问，则返回信息
//        3.如果子类没有，就看父类有没有该属性（如果父类有该属性，并且可以访问，就返回信息
//        4.如果父类没有，就按照3的规则继续找父类，直到Object
        System.out.println(son.name);
        System.out.println(son.getAge());//返回的是39
        System.out.println(son.hobby);//返回的是旅游
    }
}


class GrandPa {
    String name = "大头爷爷";
    String hobby = "旅游";
}

class Father extends GrandPa {//父类
    String name = "大头爸爸";
    private int age = 39;
    public int getAge(){
        return age;
    }
}

class Son extends Father {//子类
    String name = "大头儿子";
}