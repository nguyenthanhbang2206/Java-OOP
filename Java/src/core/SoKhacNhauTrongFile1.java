package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.*;

public class SoKhacNhauTrongFile1 {
	public static void main(String[] args) throws FileNotFoundException{
		Scanner sc = new Scanner(new File("DATA.in"));
		Map<Integer, Integer> map = new TreeMap<>();
		while(sc.hasNext()) {
			int x=sc.nextInt();
			if(map.containsKey(x)) {
				map.put(x, map.get(x) + 1);
			}else {
				map.put(x, 1);
			}
		}
		for(Map.Entry<Integer, Integer> item : map.entrySet()) {
			System.out.println(item.getKey()+" "+item.getValue());
		}
		
		sc.close();
	}
}
