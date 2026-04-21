package core;

import java.util.ArrayList;
import java.util.*;

public class LietKeSinhVienTheoNganh {
	private static class SV{
		private String ten,ma,lop,mail;
		@Override
		public String toString() {
			return String.format("%s %s %s %s", ma,ten,lop,mail);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		List<SV> list=new ArrayList<>();
		while(t-->0) {
			SV sv=new SV();
			sv.ma=sc.nextLine();
			sv.ten=sc.nextLine();
			sv.lop=sc.nextLine();
			sv.mail=sc.nextLine();
			list.add(sv);
		}
		int q=sc.nextInt();
		sc.nextLine();
		while(q-->0) {
			
			String nganh=sc.nextLine();
			System.out.println("DANH SACH SINH VIEN NGANH "+nganh.toUpperCase()+":");
			if(nganh.equals("Ke toan")) {
				list.stream().filter(s->s.ma.contains("DCKT")).forEach(System.out::println);
			}else if(nganh.equals("Cong nghe thong tin")) {
				list.stream().filter(s->s.ma.contains("DCCN") && (s.lop.charAt(0)!='E')).forEach(System.out::println);
				
			}else if(nganh.equals("An toan thong tin")) {
				list.stream().filter(s->s.ma.contains("DCAT") && (s.lop.charAt(0) != 'E')).forEach(System.out::println);
			}else if(nganh.equals("Vien thong")) {
				list.stream().filter(s->s.ma.contains("DCVT")).forEach(System.out::println);
			}else {
				list.stream().filter(s->s.ma.contains("DCDT")).forEach(System.out::println);
			}
		}
		
		
		sc.close();
	}
}
