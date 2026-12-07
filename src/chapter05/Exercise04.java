import java.util.Scanner;
public class Exercise04 {

	public static void main(String[] args) {

		Scanner myScanner = new Scanner(System.in);
		System.out.println("请输入一个数字");
		int num = myScanner.nextInt();
		if(num >= 100 && num <=999){

		int n1 = num/100 ;
		int n2 = num%100/10;
		int n3 = num%10;

		if(num == n1 * n1 * n1 + n2 * n2 * n2 + n3 * n3 *n3){
			System.out.println(num + "是水仙花数");
		}else{
			System.out.println(num + "不是水仙花数");
		 }
	    }
		else{
			System.out.println("范围不符，请重新输入");
		}
		

	}
}	