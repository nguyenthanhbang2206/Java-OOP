package core;

import java.util.Scanner;

public class KhaiBaoLopThiSinh {
	private static class SinhVien{
		private String ten, ns;
		private double m1,m2,m3;
		public SinhVien(String ten, String ns, double m1, double m2, double m3) {
			super();
			this.ten = ten;
			this.ns = ns;
			this.m1 = m1;
			this.m2 = m2;
			this.m3 = m3;
		}
		public String getTen() {
			return ten;
		}
		public void setTen(String ten) {
			this.ten = ten;
		}
		public String getNs() {
			return ns;
		}
		public void setNs(String ns) {
			this.ns = ns;
		}
		public double getM1() {
			return m1;
		}
		public void setM1(double m1) {
			this.m1 = m1;
		}
		public double getM2() {
			return m2;
		}
		public void setM2(double m2) {
			this.m2 = m2;
		}
		public double getM3() {
			return m3;
		}
		public void setM3(double m3) {
			this.m3 = m3;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		SinhVien sv=new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
		System.out.print(sv.ten + " " + sv.ns+" ");
		System.out.printf("%.1f", sv.m1+sv.m2+sv.m3);
		
		sc.close();
	}
}
