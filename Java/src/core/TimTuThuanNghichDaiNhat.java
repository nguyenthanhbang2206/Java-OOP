package core;

import java.util.*;

public class TimTuThuanNghichDaiNhat {
	private static boolean check(String s) {
		return s.equals(new StringBuilder(s).reverse().toString());
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Map<String, Integer> map=new LinkedHashMap<String, Integer>();
		int max=(int) -1e9;
		while(sc.hasNext()) {
			String s=sc.next();
			if(check(s)) {
				map.put(s, map.getOrDefault(s, 0)+1);
				max=Math.max(max, s.length());
			}
		}
		for(Map.Entry<String, Integer> item:map.entrySet()) {
			if(item.getKey().length() != max) {
				continue;
			}
			System.out.println(item.getKey()+" "+item.getValue());
		}
		sc.close();
	}
}
