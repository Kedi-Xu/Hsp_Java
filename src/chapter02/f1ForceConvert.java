/*
强制类型转换细节说明
1.当进行数据的大小从大到小，就需要用到强制转换
2.强转符号只针对于最近的操作数有效，往往会使用小括号提升优先级
3.char类型可以保存int的常量值，但不能保存int的变量值，需要强转
char c1 = 100 ;//ok
int m = 100;//ok
char c2 = m ;错误
char c3 = (char)m ;ok
System.out.println(c3);//100 对应的字符
4.byte和short类型在进行运算时，当做int类型处理




*/

public class f1ForceConvert {

	public static void main(String[] args) {
//强转符号只针对最近的操作有效
		//int x = (int)10*3.5+6*1.5;//编译错误 double→int
int x = (int)(10*3.5+6*1.5);//(int)44.0 →44
System.out.println(x);
}
}



