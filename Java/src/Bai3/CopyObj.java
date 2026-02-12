package Bai3;

import java.util.Scanner;

/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Viết hàm copy chuỗi đối tượng
 **/	
public class CopyObj {
	private static class SinhVien{
		private String fullname, code ;
		private boolean gender;
		private double mark;
		public SinhVien() {
			
		}
		public SinhVien(SinhVien b) {
			super();
			this.fullname = b.fullname;
			this.code = b.code;
			this.gender = b.gender;
			this.mark = b.mark;
		}
		public SinhVien(String fullname, String code, boolean gender, double mark) {
			super();
			this.fullname = fullname;
			this.code = code;
			this.gender = gender;
			this.mark = mark;
		}
		public String getFullname() {
			return fullname;
		}
		public void setFullname(String fullname) {
			this.fullname = fullname;
		}
		public String getCode() {
			return code;
		}
		public void setCode(String code) {
			this.code = code;
		}
		public boolean isGender() {
			return gender;
		}
		public void setGender(boolean gender) {
			this.gender = gender;
		}
		public double getMark() {
			return mark;
		}
		public void setMark(double mark) {
			this.mark = mark;
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		SinhVien[] a = new SinhVien[n];
		SinhVien[] b = new SinhVien[n];
		for(int i=0;i<a.length;i++) {
			a[i] = new SinhVien();
			sc.nextLine();
			a[i].code = sc.nextLine();
			a[i].fullname = sc.nextLine();
			a[i].gender = sc.nextBoolean();
			a[i].mark = sc.nextDouble();
		}
		for(int i=0;i<b.length;i++) {
			if(a[i] != null) {
				b[i] = new SinhVien(a[i]);
			}
		}
		for(int i=0;i<b.length;i++) {
			if(b[i]!= null) {
				System.out.println(b[i].code+" "+b[i].fullname+" "+b[i].gender+" "+b[i].mark);
			}
		}
		
		
		sc.close();
	}
}
