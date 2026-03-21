package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.*;

public class ChuanHoaXauHoTenTrongFile {
	public static String chuanHoa(String ten) {
		String[] a=ten.split("\\s+");
		String res="";
		for(String i:a) {
			StringBuilder sb=new StringBuilder(i);
			res+=sb.substring(0,1).toUpperCase()+sb.substring(1).toLowerCase()+" ";
		}
		return res.trim();
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DATA.in"));
		List<String> list=new ArrayList<>();
		while(sc.hasNext()) {
			String s = sc.nextLine().trim();
			if(s.equals("END")) {
				break;
			}
			list.add(chuanHoa(s));
		}
		for(String i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}
