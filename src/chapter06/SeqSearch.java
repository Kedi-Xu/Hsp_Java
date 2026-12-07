import java.util.Scanner;
public class SeqSearch {

	public static void main(String[] args) {

    String[]names = {"白眉鹰王","金毛狮王","紫衫龙王","青翼蝠王"};
    Scanner myScanner = new Scanner(System.in);

 	System.out.println("请输入名字");
 	String findName = myScanner.next();

 	// 遍历数组，逐一比较，如果有，则提示信息并退出
 	// 提示一个编程思想：
	 	int index = -1;
	 	for(int i = 0;i < names.length;i++){
	 		if(findName.equals(names[i])){
		 	System.out.println("恭喜你找到"+ findName);
		 	System.out.println("下标为"+ i);
		 	// 把 i 保存到index
		 	index = i;
		 	break;
	 		}
	 	}

	 	if(index == -1){//说明循环中一直没有进入过if
        System.out.println("没有找到");
	 	}

	}
}