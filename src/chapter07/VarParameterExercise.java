public class VarParameterExercise {

	public static void main(String[] args) {

		HspMethod t1 = new HspMethod();
		System.out.println(t1.showScore("Tony",129,30,100));
	
	}
}


class HspMethod{
	public String showScore(String name,int... scores){
		double totalScores = 0;
		for(int i = 0; i < scores.length;i++){
			totalScores += scores[i];
		}
		return name + "有" +scores.length +"门课总分为="+ totalScores;
	}
}