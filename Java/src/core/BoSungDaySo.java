package core;

import java.util.*;

public class BoSungDaySo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Map<Integer,Integer> map=new HashMap<>();
		int max=(int) -1e9;
		for(int i=1;i<=n;i++) {
			int x=sc.nextInt();
			map.put(x, 1);
			max=Math.max(max, x);
		}
		boolean check=true;
		for(int i=1;i<=max;i++) {
			if(map.containsKey(i)) {
				continue;
			}
			check=false;
			System.out.println(i);
		}
		if(check) {
			System.out.println("Excellent!");
		}
		sc.close();
	}
}


