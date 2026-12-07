

public class ArithmeticOperator {

	public static void main(String[] args) {

    System.out.println(10 / 4);//数学角度上是2.5，但java只给整数，因为两个最高精度都是整数
 	// 注释快捷键 ctrl +/ ，再次输入就取消
    double d = 10 / 4;//java中 10/4=2,但赋给double 2=>2.0
	//%取模就是取余
	// 在&的本质，看一个公式 
	System.out.println(10 % 3);//1 
	System.out.println(-10 % 3);//-1 
	System.out.println(10 % -3);//1 

	// ++使用
	int i = 10; 
	i++;	//自增 等价于 i=1+1 ==>  i=11
	++i;	//自增 等价于 i=1+1 ==>  i=12
	System.out.println("i=" + 1);//11


	int j = 8;
	int k = ++j;   //等价 j=j+1l; k=j
	System.out.println("k=" + k + "j=" + j);//9 9

	int j = 8;
	int k = j++; //等价 k=j,j=k+1
	System.out.println("k=" + k + "j=" + j);//8 9


}
}