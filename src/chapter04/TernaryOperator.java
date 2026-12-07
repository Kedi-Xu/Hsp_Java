


public class TernaryOperator {

	public static void main(String[] args) {
	int a = 10;
	int b = 99;
	//
	int result = a < b ? a++ :--b;
	// 输出b--
	// 先返回，再输出，输出结果是99
	System.out.println("result=" + result);//10
	System.out.println("a=" + a);//11
	System.out.println("b=" + b);//99




	}
}