public class Method02 {

	public static void main(String[] args) {

	int [][] map= {{0,0,0},{1,1,1},{1,0,3}};
	MyTools tool = new MyTools();
	tool.printArr(map);
	tool.printArr(map);
	tool.printArr(map);
	
	

	}
	
}		


class MyTools{
	//编写一个方法，接受一个二维数组
	public void printArr(int[][] map){
		// 对传入的map数组进行遍历
		System.out.println("======");
		for(int i = 0;i < map.length;i++){
			for(int j = 0;j < map[i].length;j++){
				System.out.print(map[i][j] + " ");
			}
			System.out.println();
		}
	}
}

