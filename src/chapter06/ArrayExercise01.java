public class ArrayExercise01 {

	public static void main(String[] args) {

		
		char[] litter = new char[26];
		for(int i = 0 ; i < litter.length;i++){//循环26次
			litter[i] = (char)('A' + i);// A + i是int，所以强转
		}
		System.out.println("===litter数组===");
		// 有第二个循环是为了遍历，理解 “先存，再取”
 		for(int i = 0 ; i < litter.length;i++){//循环26次
		System.out.print(litter[i] + " ");
		}
   }
}