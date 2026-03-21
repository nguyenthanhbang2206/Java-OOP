package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.Map.Entry;

public class ThongKeTuKhacNhauTrongFile {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("VANBAN.in"));
		int n=sc.nextInt();
		Map<String, Integer> map=new TreeMap<String, Integer>();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			String s=sc.nextLine().toLowerCase();
			
			String[] a=s.trim().split("[^a-z0-9]");
			for(String item:a) {
				if(item.equals("")) {
					continue;
				}
				map.put(item, map.getOrDefault(item, 0)+1);
			}
			
		}
		List<Map.Entry<String,Integer>> list=new ArrayList<>(map.entrySet());
		Collections.sort(list,new Comparator<Map.Entry<String, Integer>>() {

			@Override
			public int compare(Entry<String, Integer> o1, Entry<String, Integer> o2) {
				if(o1.getValue() != o2.getValue()) {
					return o2.getValue()-o1.getValue();
				}
				return o1.getKey().compareTo(o2.getKey());
			}
			
		});
		for(Map.Entry<String, Integer> item: list) {
			System.out.println(item.getKey()+" "+item.getValue());
		}
		sc.close();
	}
}
