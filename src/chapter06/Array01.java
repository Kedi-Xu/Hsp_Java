public class Array01 {

	public static void main(String[] args) {
	//1.double[]表示 是double类型的数组，数组名是hens
	// 2.{3,5……}表示数组的值/元素
    double[] hens = {3,5,1,3.4,2,50,7.8};
		
    // 遍历数组，得到数组的所有元素的和，使用for
    // 1.我们可以通过hens[下标]来访问数组的元素
    // 下标是从0开始编号的，比如第一个元素就是hens[0]
    // 2.通过for就可以循环的访问 数组的元素/值
    // 3.使用一个变量，totalweight将各个元素累积
    double totalWeight = 0;
    //可以通过数组名 .length得到数组大小
    for(int i = 0; i < hens.length; i++){
    	totalWeight += hens[i];
    }
    	System.out.println("总体重是"+ totalWeight
                + "平均体重是" + (totalWeight / hens.length));


	}
}