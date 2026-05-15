package core;

import java.util.HashMap;
import java.util.Map;
import java.util.*;

public class TinhThuNhapGiaoVien {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String ma=sc.nextLine();
		String ten=sc.nextLine();
		long luongCoBan=sc.nextLong();
		String id=ma.substring(0,2);
		Map<String, Long> map=new HashMap<>();
		map.put("HT", 2000000L);
		map.put("HP", 900000L);
		map.put("GV", 500000L);
		Integer heSo=Integer.parseInt(ma.substring(2));
		Long phuCap=map.get(id);
		System.out.println(ma+" "+ten+" "+heSo + " "+phuCap + " "+((luongCoBan*heSo)+phuCap));
		
		sc.close();
	}
}
