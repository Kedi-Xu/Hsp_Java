public class HomeWork09 {

	public static void main(String[] args) {
				
		Music music = new Music("<我心永恒>",3);
		System.out.println(music.play());
		
	}
}



class Music{
	String name;
	double times;
	public Music(String name,double times){
		this.name = name;
		this.times = times;
	}

	public String play(){
		return "正在播放" + this.name;
	}

	public String getInfo(){
		return "音乐的名字是" + this.name + ",时长是" + this.times;
	}

}