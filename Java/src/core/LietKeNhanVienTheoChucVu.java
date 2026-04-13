package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class LietKeNhanVienTheoChucVu {
	
	private static class Nv{
		private String ma, ten, cv;
		private long luong, thuong, pc,c, tam, thucLinh;
		
		@Override
		public String toString() {
			return String.format("%s %s %d %d %d %d", ma, ten, pc, luong, tam, c);
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		List<Nv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			sc.nextLine();
			String ten=sc.nextLine();
			String cv=sc.nextLine();
			long ln=sc.nextLong();
			int sn=sc.nextInt();
			
			
			Nv nv=new Nv();
			nv.ten=ten;
			nv.cv=cv;
			nv.luong = (long) ln*sn;
			nv.ma=String.format("NV%02d", (i+1));
			if(sn >= 25) {
				nv.thuong = (long) (0.2*nv.luong);
			}else if(sn>=22) {
				nv.thuong = (long) (0.1*nv.luong);
			}else {
				nv.thuong = 0;
			}
			if(cv.equals("GD")) {
				nv.pc=500;
			}else if(cv.equals("PGD")) {
				nv.pc=400;
			}else if(cv.equals("TP")) {
				nv.pc=300;
			}else if(cv.equals("KT")) {
				nv.pc=250;
			}else {
				nv.pc=100;
			}
			double x=(nv.pc + nv.luong)*2/3.0;
			if(x<25000) {
				nv.tam = (long)Math.round(x/1000.0) * 1000;
			}else {
				nv.tam=25000;
			}
			nv.c=nv.luong-nv.tam + nv.pc;
			list.add(nv);
			
		}
		sc.nextLine();
		String cv = sc.nextLine();
		for(Nv i:list) {
			if(i.cv.equals(cv)) {
				System.out.println(i);
			}
		}
		
		sc.close();
	}
}



