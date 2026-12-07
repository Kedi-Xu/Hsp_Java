/*
基本数据类型和String类型的转换

1.在将String类型转成 基本数据类型时，要确保String类型能够转成有效的数据
比如我们可以把“123”转成一个整数，但不会把Hello 转成一个整数

*/

//演示字符串转基本数据类型的细节

public class GStringDetail {

	public static void main(String[] args) {

	String str = "123";
	//转成int
	int n1 = Integer.parseInt(str);
	System.out.println(n1);
}
}