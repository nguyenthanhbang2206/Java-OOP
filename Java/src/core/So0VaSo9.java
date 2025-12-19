package core;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class So0VaSo9 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			Queue<Integer> queue=new LinkedList<Integer>();
			queue.add(9);
			while(true) {
				int top=queue.poll();
				if(top%n==0) {
					System.out.println(top);
					break;
				}
				queue.add(top*10);
				queue.add(top*10+9);
			}
		}
		
		sc.close();
	}
}
