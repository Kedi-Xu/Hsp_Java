public class ArrayAssign {

	public static void main(String[] args) {
	// 基本数据类型，赋值方式为值拷贝
		// n2变化不影响n1
		int n1 = 10;
		int n2 = n1;

		n2 = 80;
		System.out.println("n1=" + n1);
		System.out.println("n2=" + n2);

	// 数组默认情况下是引用传递，赋的值是地址，赋值方式为引用赋值
	// 是一个地址，arr2变化会影响到arr1
		int[] arr1 = {1,2,3};
		int[] arr2 = arr1;//把arr1赋给arr2
		arr2[0] = 10;

		System.out.println("===arr1的元素===");
		for(int i =0;i < arr1.length;i++){

		System.out.println(arr1[i]);
		}


	}
}


