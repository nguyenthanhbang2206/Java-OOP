package core;

import java.io.*;
import java.util.*;

public class SoNguyenToLonNhatTrongFile {
	public static boolean nt(int x) {
		if(x<2) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(x);i++) {
			if(x%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"))){
			ArrayList<Integer> list=(ArrayList<Integer>) ois.readObject();
			Map<Integer,Integer> map=new TreeMap<Integer, Integer>(Comparator.reverseOrder());
			for(Integer x: list) {
				if(nt(x)) {
					map.put(x, map.getOrDefault(x, 0)+1);
				}
			}
			int cnt=0;
			for(Map.Entry<Integer, Integer> item: map.entrySet()) {
				cnt+=1;
				if(cnt==11) {
					break;
				}
				System.out.println(item.getKey()+" "+item.getValue());
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
}
