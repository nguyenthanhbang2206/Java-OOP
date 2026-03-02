package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.*;

public class LoaiBoSoNguyen {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DATA.in"));
		List<String> list=new ArrayList<>();
		while(sc.hasNext()) {
			String s=sc.next();
			try {
				Integer x=Integer.parseInt(s);
			} catch (Exception e) {
				list.add(s);
				// TODO: handle exception
			}
		}
		Collections.sort(list,new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				return o1.compareTo(o2);
			}
		});
		for(String i:list) {
			System.out.print(i+" ");
		}
		sc.close();
	}
}
