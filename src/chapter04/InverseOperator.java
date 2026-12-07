public class InverseOperator {

	public static void main(String[] args) {

		System.out.println(60>20);
		System.out.println(!(60>20));

// 逻辑异或 a^b,a和b不同时，结果为true，否则为false

		boolean b = (10 > 1) ^ (3 < 5);
		System.out.println("b=" + b);

	}
}	