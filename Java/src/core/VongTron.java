package core;

import java.util.*;
import java.util.Scanner;

public class VongTron {
	private static int toHop(int n,int m) {
		if(m==0||m==n) {
			return 1;
		}
		return toHop(n-1, m-1) + toHop(n-1, m);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		Map<Character,Boolean> map=new HashMap<>();
		int cnt=0;
		for(int i=0;i<s.length();i++) {
			if(i+1<s.length() && s.charAt(i)!=s.charAt(i+1)&&i-1>=0&&s.charAt(i-1)!=s.charAt(i) && !map.containsKey(s.charAt(i))) {
				cnt++;
				map.put(s.charAt(i), true);
			}
		}
		System.out.println(toHop(cnt, 2));
		sc.close();
	}

}
