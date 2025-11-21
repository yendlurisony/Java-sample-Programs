package sample_pro;

import java.util.Scanner;

public class CheNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number:");
		int n = sc.nextInt();
		if(n>0)
			System.out.println("Positive Number");
		else if (n<0)
			System.out.println("Negative Number");
		
		else 
			System.out.print(0);
		
		sc.close();

	}

}
