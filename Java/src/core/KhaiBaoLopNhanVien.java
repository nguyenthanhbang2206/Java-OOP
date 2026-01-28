package core;

import java.util.Scanner;

public class KhaiBaoLopNhanVien {
	private static class NV{
		private String ma,ten,gt,ns,dc,mst, nkhd;

		public NV(String ten, String gt, String ns, String dc, String mst, String nkhd) {
			super();
			this.ma="00001";
			this.ten = ten;
			this.gt = gt;
			this.ns = ns;
			this.dc = dc;
			this.mst = mst;
			this.nkhd = nkhd;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		NV nv=new NV(sc.nextLine(), sc.nextLine(), sc.nextLine(),sc.nextLine(), sc.nextLine(),sc.nextLine());
		System.out.println(nv.ma+" "+nv.ten+" "+nv.gt+" "+nv.ns+" "+nv.dc+" "+nv.mst+" "+nv.nkhd);
		sc.close();
	}
}
