import java.util.Scanner;
public class Switch01 {

	public static void main(String[] args) {
	
	// 思路分析
	/*1.接收一个字符，创建Scanner对象
	2.使用switch完成匹配，并输出对应信息

    */
	Scanner myScanner = new Scanner(System.in);
	System.out.println("请输入一个字符a-g");
	char c1 = myScanner.next().charAt(0);
	// 在java中，只要是有值返回，就是一个表达式
	switch(c1){
		case 'a' :
			System.out.println("今天星期一");
			break;
		case 'b' :
			System.out.println("今天星期二");
			break;
		case 'c' :
			System.out.println("今天星期三");
			break;
		case 'd' :
			System.out.println("今天星期四");
			break;
		default:
			System.out.println("输入的字符不正确");
			

	}

	System.out.println("退出了switch，继续执行程序");

	}
}