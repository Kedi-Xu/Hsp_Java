
public class HomeWork01 {

	public static void main(String[] args) {


	int a = 10/3;
	int b = 10/5;
	int c = 10%2;

	System.out.println(a);//3
	System.out.println(b);//2
	System.out.println(c);//0
	System.out.println(-10.5%3);
	// a%b 当a是小数时，公式= a- (int)a/b*b
	// -10.5%3 = -10.5 -(-10)/3*3= -1.5
	// 注意：有小数参与的运算，最后得到的结果是近似值

	int i = 66;
	System.out.println(++i+i);//67+67=134


	String str ="88.3";//前提是字符串的格式要能转成double
	double d1 = Double.parseDouble(str);
	System.out.println(d1);

	char c1 = '对';
	String str2 = c1 + "";
	System.out.println(str2);





}
}