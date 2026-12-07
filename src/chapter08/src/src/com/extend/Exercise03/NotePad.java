package src.com.extend.Exercise03;

public class NotePad extends Computer{
    private String color;

    public NotePad(String cpu, int hardDisk, int memory, String color) {
        super(cpu, hardDisk, memory);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void printInfo(){
        System.out.println("Note信息如下===");
        System.out.println(getDetails() + "color=" + color);
    }
}
