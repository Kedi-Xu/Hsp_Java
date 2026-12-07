import java.util.Scanner;
public class Exercise03 {

	public static void main(String[] args) {

		Scanner myScanner = new Scanner(System.in);
		System.out.println("请输入一个年份");
		int year = myScanner.nextInt();

		if(year%4 == 0){
			System.out.println(year + "年是闰年");
		}
		else{
			System.out.println(year + "年不是闰年");
		}

	}
}	