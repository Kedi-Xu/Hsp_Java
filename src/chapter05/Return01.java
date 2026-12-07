public class Return01 {

	public static void main(String[] args) {

		for(int i = 1;i <= 5;i++){
			if(i == 3){
				System.out.println("Hi"+i);
				return;//用在方法是，表示跳出。
			}
			System.out.println("Hello World!");
		}
		System.out.println("go on……");



	}
}	