/*布尔类型 boolean
基本介绍
1.类型数据只允许取true 和 false，无null
2.占一个字符
3.适用于逻辑运算
if 条件

使用细节说明：
不可以用0或非0整数替代false和true，这点和c语言不同



*/
//
public class boolean01 {

	public static void main(String[] args) {

//char c1 = 97;
//char c2 = 97;
//char c2 = 97;
boolean isPass = false;
if(isPass == true){
	System.out.println("考试通过，恭喜");
} else {
System.out.println("考试没有通过，下次努力");
}
}
}