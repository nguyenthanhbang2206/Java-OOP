package core;

import java.util.Scanner;
import java.util.*;

public class HinhSao {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Map<Integer, Integer> map=new TreeMap<>();
		for(int i=0;i<n-1;i++) {
			int a=sc.nextInt();
			int b=sc.nextInt();
			map.put(a,map.getOrDefault(a, 0)+1);
			map.put(b,map.getOrDefault(b, 0)+1);
		}
		int res=0;
		boolean ok=true;
		for(Map.Entry<Integer, Integer> item: map.entrySet()) {
			int cnt=item.getValue();
			if(cnt==n-1) {
				res+=1;
				if(res>1) {
					ok=false;
					break;
				}
			}else {
				if(cnt!=1) {
					ok=false;break;
				}
			}
		}
		if(res==1 && ok) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
		sc.close();
	}
}
