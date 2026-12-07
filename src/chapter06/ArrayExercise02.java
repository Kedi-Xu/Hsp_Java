public class ArrayExercise02 {

	public static void main(String[] args) {
/*1.假定 max = arr[0]是最大值，maxIndex = 0
2.从下标1开始遍历这个数组，如果发现max < 当前元素，
说明max不是真正的最大值，我们就 max=当前元素; 
maxIndex =当前元素下标
3.遍历整个数组arr后，max就是真正的最大值，maxIndex也是对应的下标
*/

		
		int[] arr = {4,-1,9,10,23,110,-23,56,888,-256};
		int max = arr[0];//假定
		int maxIndex = 0;
		for(int i = 0 ; i < arr.length;i++){//从下标1开始遍历arr
			if(arr[i] > max){
				max = arr[i];
				maxIndex = i;
			}
 		}
 		System.out.println("最大数是" + max +",此时下标是"+ maxIndex);
   }
}