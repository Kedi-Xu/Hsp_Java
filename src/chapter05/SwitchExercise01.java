import java.util.Scanner;
public class SwitchExercise01 {

	public static void main(String[] args) {
	
	Scanner myScanner = new Scanner(System.in);
	System.out.println("请输入一个字符a-e");

	char c1 = myScanner.next().charAt(0);
	// 在java中，只要是有值返回，就是一个表达式
	switch(c1){
		case 'a' :
			System.out.println("A");
			break;
		case 'b' :
			System.out.println("B");
			break;
		case 'c' :
			System.out.println("C");
			break;
		case 'd' :
			System.out.println("D");
			break;
		case 'e' :
			System.out.println("E ");
			break;
		default:
			System.out.println("other");
			

	}

	System.out.println("退出了switch，继续执行程序");

	}
}