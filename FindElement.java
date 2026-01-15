package Array13;

import java.util.Scanner;

public class FindElement {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		int N = sc.nextInt();
		int[] arr = new int[N];
		
		for (int i=0; i<N; i++) {
			arr[i] = sc.nextInt();
		}
		int x = sc.nextInt();
		boolean found = false;
		
		for(int i=0; i<N; i++) {
			if(arr[i] == x) {
				found = true;
				break;
			}
		}
		if(found)
			System.out.println("Found");
		else
			System.out.println("Not Found");
		sc.close();
		
	}

}
