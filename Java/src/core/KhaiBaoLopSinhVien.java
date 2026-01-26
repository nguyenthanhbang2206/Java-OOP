package core;

import java.util.Scanner;

public class KhaiBaoLopSinhVien {
	private static class Sv{
		private String ten,lop,ns,msv;
		double gpa;
		public Sv(String ten, String lop, String ns, double gpa) {
			super();
			this.msv="B20DCCN001";
			this.ten = ten;
			this.lop = lop;
			this.ns = ns;
			this.gpa = gpa;
		}
		void chuanHoa() {
			StringBuilder sb=new StringBuilder(this.ns);
			if(sb.charAt(1) == '/') {
				sb.insert(0, "0");
			}
			if(sb.charAt(4) == '/') {
				sb.insert(3, "0");
			}
			this.ns=sb.toString();
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Sv sv = new Sv(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
		sv.chuanHoa();
		System.out.print(sv.msv+" "+sv.ten+" "+sv.lop+" "+sv.ns+" ");
		System.out.printf("%.2f", sv.gpa);
		sc.close();
	}
}
