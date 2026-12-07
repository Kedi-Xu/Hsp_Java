public class ArrayHomeWork041 {

	public static void main(String[] args) {

	/*已知有一个升序的数组，要求加入一个元素，该数组依然是升序
	[10,12,45,90]，添加23 
	思路：数组扩容+定位
	1.先确认 添加数应该插入到哪个索引
	2.扩容

*/

		int[] arr = {10,12,45,90};
		int insertNum = 230;
		int index = -1;//index就是要插入的位置

		//遍历 arr数组，如果发现insertNum<= arr[i]，说明i就是要插入的位置
		//使用index 保留 index =i；
	    //如果遍历完后，没有发现 insert<=arr[i]，说明index=arr.length
	    // 即：添加到arr的最后
		for(int i = 0; i < arr.length; i++){
			if(insertNum <= arr[i]){
				index = i;
				break;//找到位置就退出
			}
		}

		//判断index的值
		if(index == -1){//说明没有找到位置
			index = arr.length;
		}
		
		//扩容
		// 先创建一个新数组
		int[] arrNew = new int[arr.length + 1];
		//下面将arr的元素拷贝到arrNew，并且要跳过index的位置

		//i用来控制arrNew下标，j用来控制arr数组的下标
		for(int i = 0,j = 0; i < arrNew.length;i++){
			
			if(i != index){//说明可以把arr的元素拷贝到arrNew
				arrNew[i] = arr[j];
				j++;
			}else{
				arrNew[i] = insertNum;
			}
		}

		// 让arr指向arrNew，原来的数组废弃
		arr = arrNew;
		System.out.println("======插入后，arr数组元素情况======");
		for(int i = 0;i < arr.length;i++){
			System.out.print(arr[i] + " \t");
		}

	}
}		