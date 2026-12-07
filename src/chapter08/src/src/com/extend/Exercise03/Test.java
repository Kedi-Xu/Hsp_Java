package src.com.extend.Exercise03;

public class Test {
    public static void main(String[] args) {
        PC pc = new PC("inter", 16, 500, "IBM");
        pc.printInfo();

        NotePad notepad= new NotePad("Inter", 32, 1000, "white");
        notepad.printInfo();
    }
}
