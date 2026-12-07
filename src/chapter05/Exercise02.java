import java.util.Scanner;
public class Exercise02 {

	public static void main(String[] args) {

		Scanner myScanner = new Scanner(System.in);
		System.out.println("请输入一个整数");
		int num = myScanner.nextInt();

		if(num > 0){
			System.out.println(num + ">0");
		}
		else if(num == 0){
			System.out.println(num + "=0");
		}
		else{
			System.out.println(num + "<0");
		}

	}
}	