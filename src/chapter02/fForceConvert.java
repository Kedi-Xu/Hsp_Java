/* 基本数据类型转换
强制类型转换
介绍：自动类型转换的逆过程，将容量大的数据类型转换为容量小的数据类型
使用时要加上强制转换符（），但可能造成精度降低或溢出
需格外注意


*/
public class fForceConvert {

	public static void main(String[] args) {

int n1 = (int)1.9;
System.out.println("n1="+ n1);//1，造成数据精度损失
}
}