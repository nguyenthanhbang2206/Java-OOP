package core;

import java.util.*;
import java.util.Map.Entry;

public class LietKeVaDem {
	public static boolean check(String s) {
		for(int i=1;i<s.length();i++) {
			if(s.charAt(i) < s.charAt(i-1)) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Map<String, Integer> map=new LinkedHashMap();
		while(sc.hasNext()) {
			String x=sc.next();
			if(check(x)) {
				map.put(x, map.getOrDefault(x, 0)+1);
			}
		}
		List<Map.Entry<String, Integer>> list=new ArrayList<>(map.entrySet());
		Collections.sort(list,new Comparator<Entry<String, Integer>>() {

			@Override
			public int compare(Entry<String, Integer> o1, Entry<String, Integer> o2) {
				return o2.getValue()-o1.getValue();
			}
		});
		for(Map.Entry<String, Integer> i:list) {
			System.out.println(i.getKey()+" "+i.getValue());
		}
		sc.close();
	}
}
