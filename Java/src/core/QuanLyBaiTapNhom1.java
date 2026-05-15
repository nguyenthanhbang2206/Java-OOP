package core;

import java.util.*;

public class QuanLyBaiTapNhom1 {
	private static class SV{
		private String ma, ten, sdt;
		private int nhom;
		public SV(String ma, String ten, String sdt, int nhom) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.sdt = sdt;
			this.nhom = nhom;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		List<SV> list=new ArrayList<>();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			list.add(new SV(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextInt()));
		}
		sc.nextLine();
		Map<Integer, String> map=new HashMap<Integer, String>();
		for(int i=1;i<=m;i++) {
			map.put(i, sc.nextLine());
		}
		int q=sc.nextInt();
		while(q-->0) {
			int nhom=sc.nextInt();
			System.out.print("DANH SACH NHOM "+ nhom+":\n");
			for(SV sv:list) {
				if(sv.nhom==nhom) {
					System.out.println(sv.ma+" "+sv.ten+" "+sv.sdt);
				}
				
			}
			System.out.println("Bai tap dang ky: "+map.get(nhom));
		}
		sc.close();
	}
	
}

