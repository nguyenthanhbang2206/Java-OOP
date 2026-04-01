package core;

import java.util.ArrayList;
import java.util.*;

public class DanhSachMatHang {
	private static class MH implements Comparable<MH>{
		private static int stt=1;
		private String ten, dv, ma;
		private int mua, ban, ln;
		public MH(String ten, String dv, int mua, int ban) {
			super();
			if(stt<10) {
				ma="MH00" + stt;
			}else {
				ma="MH0" + stt;
			}
			stt++;
			this.ten = ten;
			this.dv = dv;
			this.mua = mua;
			this.ban = ban;
			this.ln = this.ban - this.mua;
		}
		@Override
		public int compareTo(MH o) {
			if(this.ln != o.ln) {
				return o.ln - this.ln;
			}
			else {
				return this.ma.compareTo(o.ma);
			}
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		List<MH> list= new ArrayList<>();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			list.add(new MH(sc.nextLine(), sc.nextLine(), sc.nextInt(), sc.nextInt()));
		}
		Collections.sort(list);
		for(MH mh : list) {
			System.out.println(mh.ma + " " + mh.ten + " " + mh.dv+" " +mh.mua+" "+mh.ban + " " +  mh.ln);
		}
		
		
		sc.close();
	}
}

