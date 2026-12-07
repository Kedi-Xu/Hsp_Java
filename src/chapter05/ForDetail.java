public class ForDetail {

	public static void main(String[] args) {

	// for循环细节  把i写在小括号里的话，i只能在循环中使用
	// 但写在外面，可以扩大范围
    
    int i =1;
    for(; i <= 20 ;){
    	System.out.println("你好"+ i);
    	i++;
		}
		System.out.println("i=" + i);
		
		// 补充
		// for(;;){   //死循环
			// System.out.println("ok~");
		
		int count =3;
		for(int i = 0,j = 0; i < count; i++, j +=2) {
    		System.out.println("i="+ i + "j=" +j);
    	}
		
	}
}	