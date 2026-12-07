public class ArrayReverse {

	public static void main(String[] args) {
	
	int[]arr1 = {11,22,33,44,55,66};
 	int[]arr2 = new int[arr1.length];

 	for(int i = 0;i < arr1.length;i++){
 		// int n = 5-i;
 		arr2[i] = arr1[5-i];

 	}
 	arr1 = arr2; //让arr1指向arr2数据空间，此时原来的就没有变量引用 
    System.out.println("===arr的元素===");
    for(int i = 0; i < arr1.length;i++){
		System.out.print(arr1[i] + " ");
	}
	}
}