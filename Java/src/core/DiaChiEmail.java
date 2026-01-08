package core;

import java.util.HashMap;
import java.util.*;

public class DiaChiEmail {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		sc.nextLine();
		Map<String, Integer> map = new HashMap<>();
		while(tc-->0) {
			String s=sc.nextLine().trim().toLowerCase();
			String[] a=s.split("\\s+");
			StringBuilder sb=new StringBuilder(a[a.length-1]);
			for(int i=0;i<a.length-1;i++) {
				sb.append(a[i].charAt(0));
			}
			String res=sb.toString();
			if(map.containsKey(res)) {
				Integer fre=map.get(res);
				map.put(res, fre+1);
				System.out.println(res+map.get(res)+"@ptit.edu.vn");
			}else {
				map.put(res, 1);
				System.out.println(res+"@ptit.edu.vn");
			}
			
		}
		
		sc.close();
	}
}
