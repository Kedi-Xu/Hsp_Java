public class MethodDetail {

	public static void main(String[] args) {

		AA a= new AA();
		int[] res = a.getSumAndSub(1,4);
		System.out.println("和="+ res[0]);
		System.out.println("差="+ res[1]);
	}

}	


class AA{

	//1.一个方法最多有一个返回值，但数组可以解决
	public int[] getSumAndSub(int n1, int n2){

		int[] resArr = new int[2];//创建一个数组
		resArr[0] = n1 + n2;
		resArr[1] = n1 - n2;
		return resArr;

	}

	//2.返回类型可以为任意类型，包含基本类型或引用类型（数组，对象

	//3.
	

}