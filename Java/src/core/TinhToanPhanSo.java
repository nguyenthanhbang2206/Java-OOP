package core;

import java.util.Scanner;

public class TinhToanPhanSo {
	private static class PS{
		private long ts,ms;
		public void tg() {
			long msc=TinhToanPhanSo.gcd(this.ts,this.ms);
			this.ts = this.ts/msc;
			this.ms = this.ms/msc;
		}
		public PS cong(PS ps2) {
			PS res=new PS();
			res.ts = this.ts * ps2.ms + this.ms*ps2.ts;
			res.ms=this.ms*ps2.ms;
			return res;
		}
		public PS nhan(PS ps2) {
			PS res = new PS();
			res.ts = this.ts * ps2.ts;
			res.ms = this.ms * ps2.ms;
			return res;
		}
		public long getTs() {
			return ts;
		}

		public void setTs(long ts) {
			this.ts = ts;
		}

		public long getMs() {
			return ms;
		}

		public void setMs(long ms) {
			this.ms = ms;
		}
	}
	
	public static long gcd(long a, long b) {
		if(b==0) {
			return a;
		}
		return gcd(b,a%b);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			PS ps=new PS();
			ps.setTs(sc.nextLong());
			ps.setMs(sc.nextLong());
			PS ps2 = new PS();
			ps2.setTs(sc.nextLong());
			ps2.setMs(sc.nextLong());
			
			PS res=ps.cong(ps2);
			res = res.nhan(res);
			res.tg();
			PS res2=ps.nhan(ps2);
			res2 = res2.nhan(res);
			res2.tg();
			System.out.print(res.getTs() + "/" + res.getMs()+" ");
			System.out.println(res2.getTs() + "/" + res2.getMs());
		}

		sc.close();
	}
}
