
/*
		数据类型（需要背下来
	一.基本数据类型
数值型  整数类型，存放整数（byte 1，short 2，int 4，long 8）
       浮点（小数）类型（float 4，double 8) 
字符型 (char 2，存放单个字符'a')
布尔型 （boolean 1 存放 true false)

	二.引用数据类型
类（class)
接口（interface）
数组（[]）



                    整数类型
 byte 1字节
 short 2字节
 int 4字节
 long 8字节

 byte n1 = 10;

 1.Java的各整数类型有固定的范围和字段长度，不受具体os影响
 2.Java的整型常量（具体值）默认为Int型，声明Long型常量需后加'l'或者'L'
 3.java程序中的变量常声明为int型，除非不足以表示大数，
 才使用Long
 4.bit：计算机中的最小存储单位 byte计算机中的基本储存单元
 1byte = 8 bit



*/

public class IntDetail {

	public static void main(String[] args) {
		int n1 = 1;  //四个字节
		//int n2 = 1L  //对不对？ 不对
		long n3 = 1l;

		 System.out.println(n1);
		 System.out.println(n3);

	}
}