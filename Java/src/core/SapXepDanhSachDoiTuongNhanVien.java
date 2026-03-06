package core;

import java.util.ArrayList;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;


public class SapXepDanhSachDoiTuongNhanVien {
	private static class Nv implements Comparable<Nv>{
		private String ma, ten, gt, ns,dc,mst,nkhd;

		public Nv(String ma, String ten, String gt, String ns, String dc, String mst, String nkhd) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.gt = gt;
			this.ns = ns;
			this.dc = dc;
			this.mst = mst;
			this.nkhd = nkhd;
		}
		@Override
		public String toString() {
			return String.format("%s %s %s %s %s %s %s", ma,ten,gt,ns,dc,mst,nkhd);
		}
		@Override
		public int compareTo(Nv o) {
			SimpleDateFormat format=new SimpleDateFormat("dd/mm/yyyy");
			
			try {
				return format.parse(this.ns).compareTo(format.parse(o.ns));
			} catch (ParseException e) {
				e.printStackTrace();
			}
			return 0;
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		List<Nv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(new Nv(String.format("%05d", (i+1)), sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
			
		}
		Collections.sort(list);
		for(Nv i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}


