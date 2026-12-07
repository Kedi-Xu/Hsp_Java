package src.com.edu.static_.codeBlock_;

public class CodeBlock01 {
    public static void main(String[] args) {
        Movie movie = new Movie("《复仇者联盟》");
        System.out.println("==================");
        Movie movie1 = new Movie("《复仇者联盟3》", 29.9, "罗素兄弟");
    }

}


class Movie {
    private String name;
    private double price;
    private String director;

    //    构造器
//    下面三个构造器都有相同的语句，显得很冗余
//    这时把所有相同的语句放到一个代码块里
//    不论调用哪个构造器，创建对象，都会先调用代码块内容
//    代码块调用的顺序优先于构造器
    {
        System.out.println("电影屏幕打开");
        System.out.println("广告开始……");
        System.out.println("电影正式开始……");
    }

    public Movie(String name, double price, String director) {
        System.out.println("Movie(String name, double price, String director)被调用");
        this.name = name;
        this.price = price;
        this.director = director;
    }

    public Movie(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public Movie(String name) {
        System.out.println("Movie(String name)被调用");
        this.name = name;
    }
}