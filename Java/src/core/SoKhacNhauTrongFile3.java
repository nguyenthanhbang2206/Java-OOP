package core;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class SoKhacNhauTrongFile3 {
	public static void main(String[] args) {
		Map<Integer, Integer> map=new TreeMap<>();
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"))){
			ArrayList<Integer> list=(ArrayList<Integer>) ois.readObject();
			for(Integer x:list) {
				if(map.containsKey(x)) {
					map.put(x, map.get(x)+1);
				}else {
					map.put(x, 1);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		for(Map.Entry<Integer, Integer> items:map.entrySet()) {
			System.out.println(items.getKey()+" "+items.getValue());
		}
	}
}
