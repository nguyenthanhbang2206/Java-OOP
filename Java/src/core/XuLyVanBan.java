package core;

import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.util.*;

public class XuLyVanBan {
	public static String chuanHoa(String s) {
		String[] a=s.split("\\s+");
		String res=a[0].substring(0,1).toUpperCase()+a[0].substring(1).toLowerCase()+" ";
		for(int i=1;i<a.length;i++) {
			res+=a[i].toLowerCase()+" ";
		}
		res= res.trim();
		return res.substring(0, res.length()-1);
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(System.in);
		String s="";
		List<String> list=new ArrayList<>();
		while(sc.hasNext()) {
			String x=sc.next();
			s+=x+" ";
			if(x.endsWith(".") || x.endsWith("?") || x.endsWith("!")) {
				list.add(s);
				s="";
			}
		}
		for(String i : list) {
			System.out.println(chuanHoa(i));
		}
		sc.close();
	}
}
