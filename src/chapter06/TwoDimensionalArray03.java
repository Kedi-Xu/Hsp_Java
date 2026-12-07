public class TwoDimensionalArray03 {

	public static void main(String[] args) {
		//有三个一维数组，但每个一维数组元素不一样

		int arr[][] = new int[3][];//创建二维数组，但只是确认一维数组的个数
		// 遍历arr每个一维数组
		for(int i = 0; i <arr.length;i++){
			// 给每个一维数组开空间new，不开空间就是空的
			arr[i] = new int[i + 1]; 

			// 遍历一维数组，并给每一个一维数组的每个元素赋值
			for(int j = 0;j < arr[i].length;j++){
				arr[i][j] = i + 1;
			}

		}

		System.out.print("===arr元素===\n");
		// 遍历arr输出
		for(int i = 0; i <arr.length;i++){
			for(int j = 0;j < arr[i].length;j++){
				System.out.print(arr[i][j] + " ");

			}
		System.out.println("");
	
		}

	}
}