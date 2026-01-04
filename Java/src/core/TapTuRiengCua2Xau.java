package core;

import java.util.*;

public class TapTuRiengCua2Xau {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		sc.nextLine();
		while(tc-->0) {
			String s=sc.nextLine();
			String[] a=s.split("\\s+");
			String t=sc.nextLine();
			String[] b=t.split("\\s+");
			Map<String, Integer> map = new TreeMap<>();
			for(String i : a) {
				map.put(i, 1);
			}
			for(String i : b) {
				if(map.containsKey(i) && map.get(i)==1) {
					map.put(i, 2);
				}
			}
			for(Map.Entry<String, Integer> items: map.entrySet()) {
				if(items.getValue() == 1) {
					System.out.print(items.getKey()+" ");
				}
			}
			System.out.println();
		}
		
		sc.close();
	}
}
