package src.com.pkg;

import java.util.Arrays;

//建议：需要使用哪个类，就导入哪个类即可，不建议使用*的方式
//import java.util.Scanner;//表示只会引入java.util包下的Scanner
//import java.util.*;//表示把java.util包下所有的类都引入（导入）
public class Import1 {
    public static void main(String[] args){
     int[] arr = {-1,20,2,13,3};
//    比如对其进行排序
//        传统方法：自己编写程序（冒泡）
        Arrays.sort(arr);
        for(int i =0;i < arr.length;i++){
            System.out.println(arr[i]+ "\t");
        }
    }
}
