package sample_pro;
import java.util.Scanner;
public class FibonacciNumber {
	public static void main(String[] args) {
		//Taking Scanner Class To Take input from the user 
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter how many terms:");
		int n = sc.nextInt();
		sc.close();
		
		int first=0 ,second=1;
		System.out.println("Fibonacci Series:");
		
		for(int i=1;i<=n;i++) {
			System.out.println(first + " ");
			int next = first+second;
			first = second;
			second = next;
		}
		
		
		
	}
}
