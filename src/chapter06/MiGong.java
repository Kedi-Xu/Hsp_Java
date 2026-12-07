public class MiGong {

	public static void main(String[] args) {
		/*
	    思路：1.先创建迷宫，用二维数组表示int[][] map = new int[8][7]
			  2.先规定map数组的元素值：0表示可以走，1表示障碍物
		*/

		int[][] map = new int[8][7];
		//3.将最上面的一行和最下面的一行，全部设置为1
		for(int i = 0; i <7;i++){
			map[0][i] = 1;
			map[7][i] = 1;
		}
		
		// //4.将最右和最左的一列，全部设置为1
		for(int i = 0; i <8;i++){
			map[i][0] = 1;
			map[i][6] = 1;
		}

		map[3][1] = 1;
		map[3][2] = 1;
		
		System.out.println("当前地图情况");
		for(int i = 0; i < map.length;i++){
			for(int j = 0; j <map[i].length;j++){
				System.out.print(map[i][j] + " ");
			}
			System.out.println();

		}
		T t1 = new T();
		t1.findAllWay(map,1,1);
		System.out.println("找路的情况如下");

		for(int i = 0; i < map.length;i++){
		for(int j = 0; j <map[i].length;j++){
			System.out.print(map[i][j] + " ");
		}
		System.out.println();

	}
	}
}	


class T{
	//使用递归回溯的思想来解决出迷宫
	// 1.findWay方法专门来找出迷宫的路径
	// 2.如果找到，就返回true，没找到，则返回true
	// 3.map就是二维数组，表示迷宫
	// 4.i,j就是小球的位置，初始化位置为（1，1)
	// 5.因为我们是递归的招录，所以先规定map数组各个值的含义
	// 0表示可以走，1表示障碍物，2表示可以走，3表示走过但走不通
	// 6.当map[6][5] =2,就说明找到通路，就可以结束，否则就继续找
	// 7.先确定一个找路的策略 下->右->上->左->
		public boolean findWay(int[][]map, int i, int j){
			if(map[6][5] ==2){
				return true;
			}else{
				if(map[i][j] == 0){//当前位置0，说明可以走但没走过
					//我们假定可以走通
					map[i][j] = 2;
					//使用找路策略，来确定该点是否真的可以走通
					if(findWay(map,i + 1, j)){//先走下
						return true;
					}else if(findWay(map,i,j+1)){//右			
						return true;
					}else if(findWay(map,i-1,j)){//上
						return true;
					}else if(findWay(map,i,j-1)){//左
						return true;
					}else{
						map[i][j] = 3;
						return false;
					}

				}else{//map[i][j]=1,2,3,
					return false;

				}
			}
	   		 
	    }
	    //修改找路策略：上右下左
	    public boolean findWay2(int[][]map, int i, int j){
			if(map[6][5] ==2){
				return true;
			}else{
				if(map[i][j] == 0){//当前位置0，说明可以走但没走过
					//我们假定可以走通
					map[i][j] = 2;
					//使用找路策略，来确定该点是否真的可以走通
					if(findWay2(map,i-1,j)){//先走上
						return true;
					}else if(findWay2(map,i,j+1)){//右			
						return true;
					}else if(findWay2(map,i+1,j)){//下
						return true;
					}else if(findWay2(map,i,j-1)){//左
						return true;
					}else{
						map[i][j] = 3;
						return false;
					}

				}else{//map[i][j]=1,2,3,
					return false;

				}
			}
	   		 
	    }
	    // 穷举法找最短路径（暂时失败了）
	    public void findAllWay(int[][]map, int i, int j){
			if(i < 0|| j<0 || i >= map.length || j >= map[0].length){
				return;
			}
			//找到终点
			if(map[6][5] ==2){
				System.out.println("找到一条路线");
				return ;
			}

				if(map[i][j] == 0){//当前位置0，说明可以走但没走过
					//标记走过
					map[i][j] = 2;
					findAllWay(map,i+1,j);
					findAllWay(map,i,j+1);			
						
					findAllWay(map,i-1,j);
						
					findAllWay(map,i,j-1);
						
					
						map[i][j] = 0;
						

				
			}
	   		 
	    }
} 
