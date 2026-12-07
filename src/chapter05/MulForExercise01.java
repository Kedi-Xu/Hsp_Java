import java.util.Scanner;
public class MulForExercise01 {

	public static void main(String[] args) {

	Scanner myScanner = new Scanner(System.in);
	double totalsum = 0;//所有学生总分
	int passNum = 0;//累计及格人数
	int classNum = 3;
	int stuNum = 5;
    for(int i = 1; i <= classNum; i++){//i表示班级数量
	double sum = 0;//一个班级的总分
			for(int j = 1; j <= stuNum; j++){
			System.out.println("请输入第" + i +"个班第" + j + "个学生的成绩");
		    double score = myScanner.nextDouble();
		    if(score >= 60){
		    	passNum++;
		    }
			sum +=score;
			System.out.println("成绩为"+ score);
			}
			System.out.println("总成绩为"+ sum + "平均分" + (sum/stuNum));
			totalsum +=sum;
}
			System.out.println("三个班总成绩为"+ totalsum + "平均分" + (totalsum/(stuNum*classNum));
			System.out.println("及格人数为"+ passNum);
			
}
}