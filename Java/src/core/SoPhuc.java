package core;

import java.util.Scanner;

public class SoPhuc {
	private static class SP{
		private int thuc, ao;
		public SP() {
			
		}
		public SP(int thuc, int ao) {
			super();
			this.thuc = thuc;
			this.ao = ao;
		}
		public SP cong(SP b) {
			SP res= new SP();
			res.thuc=this.thuc+b.thuc;
			res.ao=this.ao+b.ao;
			return res;
		}
		public SP nhan(SP b) {
			SP res= new SP();
			res.thuc=this.thuc*b.thuc - b.ao*this.ao;
			res.ao=this.thuc*b.ao+b.thuc*this.ao;
			return res;
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		while(tc-->0) {
			SP a=new SP(sc.nextInt(), sc.nextInt());
			SP b= new SP(sc.nextInt(), sc.nextInt());
			SP ab=a.cong(b);
			SP c=ab.nhan(a);
			SP d =ab.nhan(ab);
			System.out.println(c.thuc + " + "+c.ao+"i, "+d.thuc+" + "+d.ao+"i");
		}
		
		sc.close();
	}
}
