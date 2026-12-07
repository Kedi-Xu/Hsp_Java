public class eightQueen {

	public static void main(String[] args) {

		

	}
}		



class Queen{

	public boolean putQueen(int[]arr,int i){
		//arr[8]表示一共8排，arr[i]是第几排，arr[i]=几是i排第几个位置
		if(arr[0] == 0){
			return true;
		}else{
			if(putQueen(arr[i-1] == arr[i])){
				arr[i] = arr[i] +1;
			}
		}
	}


}