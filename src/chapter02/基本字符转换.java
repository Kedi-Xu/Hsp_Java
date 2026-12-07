/*
基本数据类型转换
1.自动类型转换
当java程序在进行赋值或运算时，精度小的类型自动转换为精度大的数据类型，这个就是自动类型转换
数据类型按精度（容量）大小排序（要背下来）
char——int——long——float——double
byte——short——int——long——float——double
*/

public class AutoConvert {

	public static void main(String[] args) {

//演示自动转换
int num = 'a';
double d1 = 80;
	System.out.println(num);
System.out.println(d1);
}
}