/*
自动类型转换细节


*/

public class AutoConvert {

	public static void main(String[] args) {

/*
//有多重类型的数据混合运算时
//系统首先自动将所有数据转换成容量最大的数据类型，然后再进行计算
int n1 = 10;
//float d1= n1 + 1.1 ; // 错误， n1 + 1.1 结果类型是double
double d1 = n1 + 1.1;
	System.out.println(num);
System.out.println(d1);
}
}
//细节2：精度大的数据类型赋值给精度小的，会报错
//反之则转换
*/
//		byte b1 = 10 ; // 这是对的，byte范围在-128-127
		//当把具体的数赋给byte时，（1）先判断该数是否在byte范围内，如果是，就可以
		//int n2 = 1;// n2是int类型
      	//byte b2 = n2;//错误：如果是变量赋值，判断类型
//		char c1 = b1;//错
byte b2 =1;
byte b3 = 2;
short s1 = 1;
//short s2 = b2 + s1 ; //错， b2 + s1 →int
int s2 = b2 + s1;
//byte b4 = b2 +b3;//错误：b2 + b3 →int  byte参与运算精度就会转成int




}
}