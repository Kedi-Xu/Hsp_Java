package src.com.edu.static_.Exercise;



public class Test {
    static int count = 9;

    public void count() {
        System.out.println("count=" +
                (count++));
    }

    public static void main(String args[]) {
        new Test().count();
        new Test().count();
        System.out.println(Test.count);
//        1.count= 9
//        2.count= 10
//        3.count= 11
    }
}