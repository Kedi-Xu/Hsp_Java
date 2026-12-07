import java.util.Scanner;
public class Array02 {

	public static void main(String[] args) {

	double[] scores = new double[5];
    
    //另一种写法 
    double score[];//声明数组，这时score是 null
    socres = new double[5];//分配内存空间，可以存放数据

    Scanner myScanner = new Scanner(System.in);
	int i;
    for(i = 0; i < scores.length;i++){
        System.out.println("请输入第" + (i + 1) +"个元素的值");
    scores[i] = myScanner.nextDouble();
    }
    // 输出，遍历数组
    System.out.println("==数组的元素/值情况如下：==");
    for(i = 0; i < scores.length;i++){
        System.out.println("第" + (i + 1) +"个元素的值=" + scores[i]);
    }


	}
}