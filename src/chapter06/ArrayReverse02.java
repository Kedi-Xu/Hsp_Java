public class ArrayReverse02 {

	public static void main(String[] args) {
	
	int[]arr = {11,22,33,44,55,66};
 	
 	int temp = 0;
 	int len = arr.length;//计算数组长度
	for(int i =0; i < len/2 ; i++){
		temp = arr[len -1 -i];//保存
		arr[len- 1 - i] = arr[i];
		arr[i] = temp;
	}
		System.out.println("===翻转后的数组===");
	for(int i = 0; i < len; i++){
		System.out.println(arr[i] + " \t");
	}
	}
}