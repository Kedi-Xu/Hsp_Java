/*基本数据类型和String（字符串）的转换
·基本类型转String类型
语法：将基本类型的值+""即可，案例演示如下
·String类型转基本数据类型
语法：通过基本类型的包装类调用parseXX方法即可



*/
 {public class GString {

	public static void main(String[] args) {

		int n1 = 100;
		float f1 = 1.1f;
		double d1 = 4/5;
		boolean b1 = true;
		String s1 = n1 + "";
		String s2 = f1 + "";
		String s3 = d1 + "";
		String s4 = b1 + "";

		System.out.println(s1 + "" + s2 + "" + s3 + s4 + "");
}
}		

