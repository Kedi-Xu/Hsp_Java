package src.com.edu.static_.interface_;

public class Computer {
    //
    public void work(Usb usbInterface){
//        通过接口来调用方法
        usbInterface.start();
        usbInterface.stop();
    }
}
