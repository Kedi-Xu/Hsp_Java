package src.com.edu.static_.interface_;

public class InterfacePolyArr {
    public static void main(String[] args){
//        多态数组
        Usb_[] usbs = new Usb_[2];
        usbs[0] = new Phone_();
        usbs[1] = new Camera_();

        for(int i = 0; i <usbs.length;i++){
            usbs[i].work();//动态绑定
            //进行类型的向下转型
            if(usbs[i] instanceof Phone_){//判断他的运行类型
                ((Phone_) usbs[i]).call();
            }
        }
        }
}


interface Usb_{
    void work();
}
class Phone_ implements Usb_{
    public void call(){
        System.out.println("手机可以打电话……");
    }

    @Override
    public void work() {
        System.out.println("手机工作中……");
    }
}
class Camera_ implements Usb_{
    @Override
    public void work() {
        System.out.println("相机工作中……");
    }
}