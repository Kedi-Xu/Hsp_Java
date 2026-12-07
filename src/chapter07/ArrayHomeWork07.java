
public class ArrayHomeWork07 {

	public static void main(String[] args) {

		int[] arr= {20,-1,89,2,890,7};
		int temp = 0;//辅助交换

		for(int i =0; i <arr.length-1;i++){//外层循环，几轮比较
			for(int j = 0; j <arr.length - 1- i;j++){//每轮的比较次数
				if(arr[j] > arr[j+1]){
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
			
		System.out.println("===排序后===");
		for(int i =0;i < arr.length;i++){
			System.out.println(arr[i] + "");
		}
	}
}
