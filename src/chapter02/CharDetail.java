/*
1.字符常量是用（''）单引号括起来的单个字符，例如：
char c1 = 'a';   char c2 = '字'
2.java中允许使用转义字符'\'来将其后的字符转变为特殊字符型常量
例如： char c3 = '\n';  // '\n'表示为换行符
3.在java中，char的本质是一个整数，在输出时，
是unicode码对应的字符
4.可以直接给char赋一个整数，然后输出时，会按照对应的
unicode码输出字符
5.char类型是可以运算的，相当于一个整数
如果要输出数字，那就用int



*/
public class CharDetail {

	public static void main(String[] args) {

//char c1 = 97;
//char c2 = 97;
//char c2 = 97;
char c5 = 'b' + 1;



	//System.out.println(c1);
	System.out.println((int)c5);
	System.out.println(c5);//输出99对应的字符
}
}