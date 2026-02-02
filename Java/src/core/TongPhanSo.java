package core;

import java.util.Scanner;
class PSo {
	private long ts,ms;
	public void tg() {
		long msc=TongPhanSo.gcd(this.ts,this.ms);
		this.ts = this.ts/msc;
		this.ms = this.ms/msc;
	}
	public PSo cong(PSo ps2) {
		PSo res=new PSo();
		res.ts = this.ts * ps2.ms + this.ms*ps2.ts;
		res.ms=this.ms*ps2.ms;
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
public class TongPhanSo {
	public static long gcd(long a, long b) {
		if(b==0) {
			return a;
		}
		return gcd(b,a%b);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		PSo ps=new PSo();
		ps.setTs(sc.nextLong());
		ps.setMs(sc.nextLong());
		PSo ps2 = new PSo();
		ps2.setTs(sc.nextLong());
		ps2.setMs(sc.nextLong());
		PSo res=ps.cong(ps2);
		res.tg();
		System.out.println(res.getTs() + "/" + res.getMs());
		sc.close();
	}
}
