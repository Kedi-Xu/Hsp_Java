public class SwitchDetail {

	public static void main(String[] args) {
	// 细节1.表达式数据类型，应该和case后的常量一致，或者是可以自动转成可以相互比较的类型，比如输入的是字符，而常量是int
	// 细节三

		char c ='b';
		//char c2 = 'c';
		switch(c) {
		 	case 'a':
		 		System.out.println("OK1");
	 			break;
		 	case 'b' ://比如20可以，hello不行
		 		System.out.println("OK2");
	 			break;
		 	default:
		 		System.out.println("OK3");
	 			
		}

		System.out.println("退出switch，程序继续执行");
	}
}