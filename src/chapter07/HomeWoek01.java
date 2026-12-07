public class HomeWoek01 {

	public static void main(String[] args) {
			
		A a = new A(2,3.3,9,10.2);
		System.out.println("最大的数是" + max);
		
	}
}


class A{
	public double max(double...nums){
		for(int i = 0;i <nums.length;i++){
			int max = nums[0];
			if(nums[0] < nums[i]){
				max = nums[i];
			}
		}
		return max;
	}
}