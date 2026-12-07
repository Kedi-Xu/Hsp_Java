/*
第三章.变量

使用步骤
1.声明变量
int a;
2.赋值
6=60；  //应该这么说：把60赋给a
3.使用system.out.printin(a)
8*/
public class notebook {

	public static void main(String[] args) {
/*int a;
a = 800;
System.out.println(a);
*/

//1.定义变量
//记录人的信息
int age = 20;
double score = 88.6;
char gender = '男';
String name = "Jack";
//输出信息
System.out.println("人的信息如下");
System.out.println(name);
System.out.println(age);
System.out.println(score);
System.out.println(gender);
}
}

/*
1.变量表示内存中的一个存储区域
2.该区域有自己的名称 变量名和类型
3.变量必须先声明后使用
4.该区域的数据/值可以在同一类型范围内不断变化
5.变量在同一作用域不能重名
前面有了 int a = 80
后面不能再有int a=77，但是可以有单独的 a = 77
但如果
class Dod {
	再来一个int a = 77 是可以的
6.变量=变量名+值+数据类型 变量三要素