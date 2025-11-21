package sample_pro;

import java.util.Scanner;

public class ChEv {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number:");
		int n = sc.nextInt();
		sc.close();
		
		if(n%2==0) {
			System.out.println("Even Number");
		}
		else {
			System.out.println("Not An Even Number");
		}

	}

}
