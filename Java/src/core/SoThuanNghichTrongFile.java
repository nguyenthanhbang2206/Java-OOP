package core;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class SoThuanNghichTrongFile {
	public static boolean check(Integer n) {
		if(n<10) {
			return false;
		}
		int tmp=n;
		int dem=0;
		int rev=0;
		while(n != 0) {
			int r=n%10;
			if(r%2==0) {
				return false;
			}
			n/=10;
			dem++;
			rev=rev*10+r;
		}
		return dem%2==1 && rev==tmp;
	}
	public static void main(String[] args) {
		Map<Integer, Integer> map1=new TreeMap<>();
		Map<Integer, Boolean> map2=new HashMap<Integer, Boolean>();
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"))){
			ArrayList<Integer> a=(ArrayList<Integer>) ois.readObject();
			for(Integer i:a) {
				if(check(i)) {
                    map1.put(i, map1.getOrDefault(i, 0) + 1);
					map2.put(i, false);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA2.in"))){
			ArrayList<Integer> a=(ArrayList<Integer>) ois.readObject();
			for(Integer i:a) {
				if(check(i)) {
					if(map2.containsKey(i) ) {
						map1.put(i, map1.getOrDefault(i, 0)+1);
						map2.put(i, true);
					}
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		int dem=0;
		for(Map.Entry<Integer, Integer> items: map1.entrySet()) {
		
			if(map2.containsKey(items.getKey()) && map2.get(items.getKey()) == true) {
				
				System.out.println(items.getKey() +" "+items.getValue());
				dem++;
				if(dem==10){
				    break;
				}
			}
		}
		
	}
}