package core;

import java.util.Scanner;

public class SoUuThe {
	public static String solve(String s) {
		int i=0;
		int chan=0,le=0;
		for(char c : s.toCharArray()) {
			
			if(!Character.isDigit(c) ) {
				return "INVALID";
			}
			if(i==0 && c=='0') {
				return "INVALID";
			}
			i++;
			if((c-'0') %2==1) {
				le++;
			}else chan++;
		}
		if(s.length() % 2==0 && chan>le) {
			return "YES";
		}
		if(s.length() % 2==1 && chan<le) {
			return "YES";
		}
		return "NO";
		
	}
	public static void main(String[] args) {
	
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		while(t-->0) {
			String s=sc.nextLine();
			System.out.println(solve(s));
		}
		sc.close();
	}
}
