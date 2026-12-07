package src.com.extend.Exercise03;

public class PC extends Computer{
    private String brand;//品牌
//体现继承设计的基本思想：父类的构造器完成父类属性初始化
//    子类构造器完成子类属性初始化
    public PC(String cpu, int hardDisk, int memory, String brand) {
        super(cpu, hardDisk, memory);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void printInfo(){
        System.out.println("PC信息如下");
//        调用父类的getDetail方法，得到相关属性
        System.out.println(getDetails() + "brand=" +brand);;

    }
}
