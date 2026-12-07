public class MethodParameter01 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		// 创建aa对象
		AA obj = new AA();
		obj.swap(a,b);//调用swap
		System.out.println("main方法 a=" + a + " b=" + b);//a=10,b=20

	}
}	


class AA{
	public void swap(int a,int b){
		// 完成了a和b的交换
		System.out.println("\na和b交换前的值\na=" + a + "\tb=" + b);//a=10,b=20
		int tmp = a;
		a = b;
		b = tmp;
		System.out.println("\na和b交换后的值\na=" + a + "\tb=" + b);//a =20 b=10
	}


}