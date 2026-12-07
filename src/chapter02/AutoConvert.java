/*
基本数据类型转换
1.自动类型转换
当java程序在进行赋值或运算时，精度小的类型自动转换为精度大的数据类型，这个就是自动类型转换
数据类型按精度（容量）大小排序（要背下来）
第一种：char——→int——→long——→→float——→double
第二种：byte——→short——→int——→long—→float——→double（可以往右转换
3.byte short char之间不会自动相互转换
4.byte short char 他们三者可以计算，在计算时首先转换为int
5.boolean不参与运算
6.自动提升原则：表达式结果的类型自动提升为 操作数中最大的类型
byte、short、char 在进行算术运算时，会先自动提升为 int。

*/



public class AutoConvert {

	public static void main(String[] args) {

//演示自动转换
//int num = 'a';
//double d1 = 80;
	//System.out.println(num);
//System.out.println(d1);

byte b4 = 1;
short s3 = 100;
int num200 = 1;
double num300 = 1.1 ;

double num500 = b4 + s3 + num200 + num300;

}
}