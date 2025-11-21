package sample_pro;

public class ByPr {
	public static void main(String[] args) {
		//byte contains only the value up to  127 only if you give 128 
		//it will give type mismatch error - "cannot convert from int to byte"
		byte myNum = 127;
		System.out.print(myNum);
	}

}
