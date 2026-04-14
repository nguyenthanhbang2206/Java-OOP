package core;

import java.math.BigDecimal;
import java.util.Scanner;

public class BaiToanTuyenSinh {
	private static class TS{
		private String ma, ten;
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
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		TS ts = new TS(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
		double x;
		if(ts.ma.charAt(2) == '1') {
			x=0.5;
		}else if(ts.ma.charAt(2) == '2') {
			x=1;
		}else {
			x=2.5;
		}
		double sum=ts.toan*2+ts.ly+ts.hoa;
		System.out.print(ts.ma+" "+ts.ten+" "+new BigDecimal(x).stripTrailingZeros()+" "+new BigDecimal(sum).stripTrailingZeros()+" ");
		if(sum+x >= 24) {
			System.out.print("TRUNG TUYEN");
		}else {
			System.out.println("TRUOT");
		}
		sc.close();
	}
}
