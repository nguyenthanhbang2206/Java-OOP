package core;


import java.util.*;

public class SapXepBangGiaXangDau {
	private static class HH{
		String ma, hang;
		long sl, gia, thue, tt;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<HH> list=new ArrayList<SapXepBangGiaXangDau.HH>();
		for(int i=1;i<=n;i++) {
			String ma=sc.next();
			int sl=sc.nextInt();
			HH hh=new HH();
			hh.ma=ma;
			if(ma.contains("BP")){
				hh.hang="British Petro";
			}else if(ma.contains("ES")) {
				hh.hang="Esso";
			}else if(ma.contains("SH")) {
				hh.hang="Shell";
			}else if(ma.contains("CA")) {
				hh.hang="Castrol";
			}else if(ma.contains("MO")){
				hh.hang="Mobil";
			}else {
				hh.hang = "Trong Nuoc";
			}
			if(ma.charAt(0)=='X') {
				hh.gia=128000;
				hh.tt=sl*hh.gia;
				if( hh.hang.equals("Trong Nuoc")) {
					hh.thue=0;
				}
				else {
					hh.thue=(long) (0.03 * hh.tt);
				}
				hh.tt=hh.tt+hh.thue;
				
			}else if(ma.charAt(0)=='D') {
				hh.gia=11200;
				hh.tt=sl*hh.gia;
				if( hh.hang.equals("Trong Nuoc")) {
					hh.thue=0;
				}
				else {
					hh.thue=(long) (0.035 * hh.tt);
				}
				hh.tt=hh.tt+hh.thue;
			}else {
				hh.gia=9700;
				hh.tt=sl*hh.gia;
				if( hh.hang.equals("Trong Nuoc")) {
					hh.thue=0;
				}
				else {
					hh.thue=(long) (0.02 * hh.tt);
				}
				hh.tt=hh.tt+hh.thue;
			}
			list.add(hh);
		}
		Collections.sort(list,new Comparator<HH>() {

			@Override
			public int compare(HH o1, HH o2) {
				return Long.compare(o2.tt, o1.tt);
			}
		});
		for(HH i:list) {
			System.out.println(i.ma +" "+i.hang+" "+i.gia+" "+i.thue+" "+i.tt);
		}
		sc.close();
	}
}

