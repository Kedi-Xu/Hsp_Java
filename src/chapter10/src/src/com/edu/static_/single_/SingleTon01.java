package src.com.edu.static_.single_;

public class SingleTon01 {
    public static void main(String[] args){
//       通过方法获取对象
//        GirlFriend instance = GirlFriend.getInstance();
//       System.out.println(instance);
//
//        GirlFriend instance2 = GirlFriend.getInstance();
//        System.out.println(instance2);
        System.out.println(GirlFriend.n1);
        }
}


class GirlFriend{
    public static int n1 = 100;
    private String name;
//    为了能够在静态方法中返回gf对象，需要将其修饰为static
    private static GirlFriend gf = new GirlFriend("小红");
//如何保证我们只能创建一个GirlFriend
    //步骤-单例模式-饿汉式
//    1.构造器私有化
//    2.在类的内部直接创建（该对象是Static)
//    3.提供一个公共的static方法，返回gf对象
    private GirlFriend(String name) {
        System.out.println("构造器被调用");
        this.name = name;
    }
    public static GirlFriend getInstance(){
        return gf;
    }

    @Override
    public String toString() {
        return "GirlFriend{" +
                "name='" + name + '\'' +
                '}';
    }
}