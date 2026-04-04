package core;

import java.util.Scanner;

public class BaiToanTinhCong {
	private static class Nv{
		private static int stt=1;
		private String ten, ma;
		private long luongCoBan, luongThang, thuong, phuCap, thuNhap;
		private int soNgayCong;
		private String chucVu;
		public Nv() {
			
		}
		public Nv(String ten, long luongCoBan, int soNgayCong, String chucVu) {
			super();
			if(stt <10) {
				ma="NV0"+stt;
			}else {
				ma="NV"+stt;
			}
			stt++;
			this.ten = ten;
			this.luongCoBan = luongCoBan;
			this.soNgayCong = soNgayCong;
			this.chucVu = chucVu;
			this.luongThang = this.luongCoBan*soNgayCong;
			if(soNgayCong >= 25) {
				this.thuong =  (long) (luongThang*0.2);
			}else if(soNgayCong >=22) {
				this.thuong =  (long) (luongThang*0.1);
			}
			if(this.chucVu.equals("GD")) {
				this.phuCap=250000;
			}else if(this.chucVu.equals("PGD")) {
				this.phuCap=200000;
			}else if(this.chucVu.equals("TP")) {
				this.phuCap=180000;
			}else if(this.chucVu.equals("NV")){
				this.phuCap=150000;
			}
			this.thuNhap=luongThang+thuong+phuCap;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String ten=sc.nextLine();
		long luongCoBan=sc.nextLong();
		int soNgayCong=sc.nextInt();
		sc.nextLine();
		String chucVu=sc.nextLine();
		Nv nv=new Nv(ten,luongCoBan, soNgayCong, chucVu);
		System.out.println(nv.ma+" "+nv.ten+" "+nv.luongThang+" " + nv.thuong+" "+nv.phuCap+" "+nv.thuNhap);
		sc.close();
	}
}
