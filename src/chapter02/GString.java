/*基本数据类型和String（字符串）的转换
·基本类型转String类型
语法：将基本类型的值+""即可，案例演示如下
·String类型转基本数据类型
语法：通过基本类型的包装类调用parseXX方法即可



*/
 
 	public class GString {

	public static void main(String[] args) {
//基本数据类型转String
		int n1 = 100;
		float f1 = 1.1f;
		double d1 = 4.5;
		boolean b1 = true;
		String s1 = n1 + "";
		String s2 = f1 + "";
		String s3 = d1 + "";
		String s4 = b1 + "";

		System.out.println(s1 + "" + s2 + "" + s3 + s4 + "");

 		System.out.println("============");
//String-对应的基本数据类型
		String s5 = "123";
//解读 使用 基本数据类型对应的包装类的相应方法，得到基本数据类型			
		int num1 = Integer.parseInt(s5);
		double num2 = Double.parseDouble(s5);
		float num3 = Float.parseFloat(s5);
		boolean b = Boolean.parseBoolean("true");
		System.out.println(num1);
//怎么把字符串转成字符char->含义是指 把字符串的第一个字符得到
        System.out.println(s5.charAr(0))
//解读 s5.carAt(0) 得到s5字符串的第一个字符
}
}		

