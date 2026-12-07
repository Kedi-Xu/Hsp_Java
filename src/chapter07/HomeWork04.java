public class HomeWork04 {

	public static void main(String[] args) {
			
		A03 a = new A03();
		int[]arr = {1,3,5,9};
		int[]newArr = a.copyArr(arr);
		System.out.println("新数组为:");
		for(int i = 0;i <newArr.length;i++){
			System.out.print(newArr[i] +" ");
		}
	}
}


class A03{
	public int[] copyArr(int[]arr){
		int[] newArr = new int[arr.length];
		// 在堆中创建了一个长度为arr.length长度的新数组
		for(int i = 0;i < arr.length;i++){
			newArr[i] = arr[i];
		}
	
		return newArr;
	}
}