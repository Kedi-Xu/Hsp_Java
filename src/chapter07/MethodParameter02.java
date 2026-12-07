public class MethodParameter02 {

	public static void main(String[] args) {

		B b = new B();
		int[] arr = {1,2,3};
		b.test100(arr);
		System.out.print(" main的 arr数组： ");
		for(int i = 0;i < arr.length;i++){
			System.out.print(arr[i] + "\t");
		}
		System.out.println();

	}
}	


class B{
	public void test100(int[] arr){
		arr[0] = 200;
		System.out.print(" test100的 arr数组： ");
		for(int i = 0;i < arr.length;i++){
			System.out.print(arr[i] + "\t");
		}
		System.out.println();

	}
}