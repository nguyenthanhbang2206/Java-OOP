package core;

import java.util.Scanner;

public class CatDoi {
	public static void solve(String s) {
		boolean ok = true;
		boolean mot=false;
		for(char c: s.toCharArray()) {
			if(c!='0' && c!='1' && c!='8' && c!='9') {
				ok=false;
				break;
			}
			if(c=='1') {
				mot=true;
				break;
			}
			
		}
		if(!ok || !mot) {
			System.out.println("INVALID");
		}
		else {
			boolean first=true;
			for(char c:s.toCharArray()) {
				if(c!='1' && first) {
					continue;
				}
				first=false;
				if(c=='1') {
					System.out.print("1");
				}else {
					System.out.print("0");
				}
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			String s=sc.next();
			solve(s);
			System.out.println();
		}
	
		sc.close();
	}
}
