package sample_pro;

import java.util.Scanner;

public class EvNu {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a number:");
	int n = sc.nextInt();
	sc.close();
	if(n%2 ==0) {
		System.out.print("Even Number");
	}
	else {
		System.out.print("Not Even");
	}
	
	}
}

