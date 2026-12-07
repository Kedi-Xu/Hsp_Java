public class DoWhile01 {

	public static void main(String[] args) {

		for(int i = 0 ; i < 100;){
			for (int j = 0; j < 100; j+=4){
				if(i == j)System.out.println(j);
			}
		}




	}
}