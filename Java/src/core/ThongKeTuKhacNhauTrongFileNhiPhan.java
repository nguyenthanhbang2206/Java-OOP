package core;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;
import java.util.*;
import java.util.Map.Entry;

public class ThongKeTuKhacNhauTrongFileNhiPhan {
	public static void main(String[] args) throws FileNotFoundException {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"))){
			ArrayList<String> list=(ArrayList<String>) ois.readObject();
			Map<String,Integer> map=new HashMap<String, Integer>();
			for(String i:list) {
				String[] a=i.trim().toLowerCase().split("[^a-z0-9]");
				for(String j:a) {
					if(j.equals("")) {
						continue;
					}
					map.put(j, map.getOrDefault(j, 0)+1);
				}
			}
			List<Map.Entry<String, Integer>> sort=new ArrayList<Map.Entry<String,Integer>>(map.entrySet());
			Collections.sort(sort,new Comparator<Map.Entry<String, Integer>>() {

				@Override
				public int compare(Entry<String, Integer> o1, Entry<String, Integer> o2) {
					if(!o1.getValue().equals(o2.getValue())) {
						return o2.getValue()-o1.getValue();
					}
					return o1.getKey().compareTo(o2.getKey());
				}
				
			});
			for(Map.Entry<String, Integer> i: sort) {
				System.out.println(i.getKey()+" "+i.getValue());
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
