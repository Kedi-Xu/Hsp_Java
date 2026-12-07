public class TwoDimensionalArray01 {

	public static void main(String[] args) {


		int[][] arr = {{0,0,0,0,0,0},
						{0,0,1,0,0,0},
						{0,2,0,3,0,0},
						{0,0,0,0,0,0}};
		
		System.out.println("二维数组的元素个数" + arr.length);
		//1.二维数组的每个元素是一堆数组，所以如果需要得到每个一维数组的值，
	    //还需要再次遍历
	    //2.如果我们要访问 第(i+1)个一维数组的第j+1个值
	    // arr[i][j]
	    //举例：访问3
		System.out.println("第三个一维数组的第四个值是"+arr[2][3]);

		for(int i = 0;i < arr.length;i++){//遍历二维数组的每个元素
			//遍历二维元素的每个元素（数组
			// 1.arr[i]二位数组的第i+1个元素
			// 2.arr[i].length 得到对应的每个一维数组的长度
			for(int j = 0; j<arr[i].length;j++){
			System.out.print(arr[i][j] + " ");//输出了一维数组
			}
			System.out.println();
		}

	}
}