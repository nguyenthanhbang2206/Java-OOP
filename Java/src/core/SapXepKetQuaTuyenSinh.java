package core;

import java.util.*;

public class SapXepKetQuaTuyenSinh {
	private static class TS implements Comparable<TS>{
		private String ma, ten,tt;
		private double toan,ly,hoa,sum,x;
		public TS(String ma, String ten, double toan, double ly, double hoa) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.toan = toan;
			this.ly = ly;
			this.hoa = hoa;
		}
		@Override
		public int compareTo(TS o) {
			if(this.sum !=o.sum) {
				return Double.compare(o.sum, this.sum);
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
		
		
	}
	public static String format(double x) {
		if(x==(int)(x)) {
			return String.format("%.0f", x);
		}else {
			return String.format("%.1f", x);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		List<TS> list=new ArrayList<>();
		
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			TS ts=new TS(sc.nextLine(),sc.nextLine(),sc.nextFloat(),sc.nextFloat(),sc.nextFloat());
			double x=0.0;
			if(ts.ma.startsWith("KV1")) {
				x=0.5;
			}else if(ts.ma.startsWith("KV2")) {
				x=1.0;
			}else if(ts.ma.startsWith("KV3")){
				x=2.5;
			}
			double sum=ts.toan*2+ts.ly+ts.hoa;
			
			if(sum+x >= 24) {
				ts.tt="TRUNG TUYEN";
			}else {
				ts.tt="TRUOT";
			}
			ts.x=x;
			ts.sum=sum+x;
			list.add(ts);
		}
		Collections.sort(list);
		for(TS i :list) {
			System.out.println(i.ma+" "+i.ten+" "+format(i.x)+" "+format(i.sum)+" "+i.tt);
		}
		
		sc.close();
	}
}

