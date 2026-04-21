package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.*;

public class ChuanHoaVaSapXep {
	public static String chuanHoa(String s) {
		String[] a=s.split("\\s+");
		String res="";
		for(String i:a) {
			res+=i.substring(0,1).toUpperCase()+i.substring(1).toLowerCase()+" ";
		}
		return res.trim();
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DANHSACH.in"));
		List<String> list=new ArrayList<>();
		while(sc.hasNextLine()) {
			String s=chuanHoa(sc.nextLine().trim());
			list.add(s);
		}
		Collections.sort(list, new Comparator<String>() {

			@Override
			public int compare(String o1, String o2) {
				String[] a1=o1.split("\\s+");
				String[] a2=o2.split("\\s+");
				if(!a1[a1.length-1].equals(a2[a2.length-1])) {
					return a1[a1.length-1].compareTo(a2[a2.length-1]);
				}
				else if(!a1[0].equals(a2[0])) {
					return a1[0].compareTo(a2[0]);
				}else {
					String s=String.join(" ", Arrays.copyOfRange(a1, 1, a1.length-1));
					String t=String.join(" ", Arrays.copyOfRange(a2, 1, a2.length-1));
					return s.compareTo(t);
				}
			}
		});
		for(String i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}
