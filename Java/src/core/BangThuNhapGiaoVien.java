package core;

import java.util.ArrayList;
import java.util.*;

public class BangThuNhapGiaoVien {
	private static class GV{
		private String ma, ten;
		private int hs;
		private long lcb, pc,sum;
		public GV(String ma, String ten, long lcb) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.lcb = lcb;
			String s=this.ma.substring(0,2);
			if(s.equals("HT")) {
				this.pc=2000000;
			}else if(s.equals("HP")) {
				this.pc=900000;
			}else {
				this.pc=500000;
			}
			this.hs=Integer.parseInt(this.ma.substring(2));
			this.sum=this.lcb * this.hs + this.pc;
			
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		List<GV> list=new ArrayList<>();
		int n=sc.nextInt();
		boolean check=true;
		int cntHT=0;
		int cntHP=0;
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			GV gv=new GV(sc.nextLine(),sc.nextLine(),sc.nextLong());
			String s=gv.ma.substring(0,2);
			if(s.equals("HT")) {
				if(cntHT < 1) {
					list.add(gv);
				}
				cntHT++;
			}else if(s.equals("HP")){
				if(cntHP < 2) {
					list.add(gv);
				}
				cntHP++;
			}else {
				list.add(gv);
			}
			
		}
		for(GV gv:list) {
			System.out.println(gv.ma+" "+gv.ten+" "+gv.hs+" "+gv.pc+" "+gv.sum);
		}
		sc.close();
	}
}


