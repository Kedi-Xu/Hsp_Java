package chapter09.houserent.service;

import com.houserent.domain.House;

public class HouseService {

    private House[] houses;//用于存放House对象
//构造器
    public HouseService(int size) {
        //new houses
        houses = new House[size];//当创建HouseService对象，指定数组大小
        houses[0] = new House(1,"Peter","999901","皇后区",2000,"未出租");

    }


    //list方法，返回houses
    public House[] list(){
        return houses;
    }
}
