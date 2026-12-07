package src.com.edu.static_.interface_;
//Phone 类 实现 Usb
//即Phone需要实现USC接口规定/声明的方法
public class Phone implements Usb {
    @Override
    public void start() {
        System.out.println("手机开始工作……");
    }

    @Override
    public void stop() {
        System.out.println("手机停止工作……");

    }
}
