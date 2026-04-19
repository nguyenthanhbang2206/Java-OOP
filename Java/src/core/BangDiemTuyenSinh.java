package core;


import java.util.ArrayList;
import java.util.*;

public class BangDiemTuyenSinh {
	private static class TS{
		private String ma, ten,tt;
		private double toan,ly,hoa;
		public TS(String ma, String ten, double toan, double ly, double hoa) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.toan = toan;
			this.ly = ly;
			this.hoa = hoa;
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
			list.add(ts);
		}
		for(TS i :list) {
			double x=0.0;
			if(i.ma.startsWith("KV1")) {
				x=0.5;
			}else if(i.ma.startsWith("KV2")) {
				x=1.0;
			}else if(i.ma.startsWith("KV3")){
				x=2.5;
			}
			double sum=i.toan*2+i.ly+i.hoa;
			
			if(sum+x >= 24) {
				i.tt="TRUNG TUYEN";
			}else {
				i.tt="TRUOT";
			}
			System.out.println(i.ma+" "+i.ten+" "+format(x)+" "+format(sum)+" "+i.tt);
		}
		
		sc.close();
	}
}

