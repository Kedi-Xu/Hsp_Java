public class BubbleSort {

	public static void main(String[] args) {
 	int[]arr = {24,69,80,57,13,100,1,-110,-1};
 	int temp = 0;//用于辅助交换的变量
 		for(int i = 0;i < arr.length - 1;i++){//外层循环四次


		 	for(int j = 0;j< arr.length - 1;j++){//从4次比较>3次比较>2次
		 		if(arr[j] > arr[j+1]){
		 			temp = arr[j];
		 			arr[j] = arr[j + 1];
		 			arr[j + 1] = temp;
		 		}
		 	}

		 	System.out.println("\n===第"+ (i+1) +"轮排序后===");
		 	for(int j = 0; j <arr.length;j++){
		 		System.out.print(arr[j] + "\t");
		 	}
		}


	}
}