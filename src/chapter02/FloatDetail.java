/*
浮点类型
单精度 float 4字节
双精度 double 8字节

说明
1.浮点数在机器中存放形式的简单说明
浮点数=符号位+指数位+尾数位
2.尾数部分可能丢失，造成精度损失（小数都是近似值）

浮点使用细节
1.和整数类型类似，不受具体os影响
2.Java的浮点型常量（具体值）默认为Double类型
声明Float型常量后需要加'f'或 'F'
3.浮点型常量有两种表示形式
  十进制数形式： 如5.12   512.0f   .512（必须有小数点
  科学计数法形式： 如5.12e2[5.12*10的二次方]  
  5.12E-2[5.12除以10的二次方]
4.通常情况下用double，因为它比float型更精确
5.浮点数使用陷阱
2.7  和 8.1/3
重点：当我们对运算结果是小数的数进行相等判断时，要注意
应该是以两个数的差值的绝对值，在某个精度范围类判断


*/ 


public class FloatDetail {

	public static void main(String[] args) {
	//float num = 1.1; //错误的
	//float num9 = 2.1234567851f; 
	//double num = 1.1F;
    //double num10 = 2.1234567851; //等价0.123
		double num11 = 2.7;
		double num12 = 8.1 / 3;//输出了一个接近2.7的小数

		 //System.out.println(num11);

if(Math.abs(num11 - num12) < 0.0000001) {
System.out.println("差值非常小，规定相等");
}
	System.out.println(Math.abs(num11 - num12));

	}
}