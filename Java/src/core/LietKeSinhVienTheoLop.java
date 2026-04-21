package core;

import java.util.*;

public class LietKeSinhVienTheoLop {
	private static class Sv{
		private String ma,ten,lop,mail;

		public Sv(String ma, String ten, String lop, String mail) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.lop = lop;
			this.mail = mail;
		}

		
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		List<Sv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(new Sv(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
		}
		int q=sc.nextInt();
		sc.nextLine();
		while(q-->0) {
			String lop=sc.nextLine();
			System.out.println("DANH SACH SINH VIEN LOP "+lop+":");
			for(Sv i:list) {
				if(i.lop.equals(lop)){
					System.out.println(i.ma+" "+i.ten+" "+i.lop+" "+i.mail);
				}
			}
		}
		
		sc.close();
	}
}

