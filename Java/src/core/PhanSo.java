package core;

import java.util.Scanner;
class PS{
	private long ts,ms;
	public void tg() {
		long msc=PhanSo.gcd(this.ts,this.ms);
		this.ts = this.ts/msc;
		this.ms = this.ms/msc;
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
public class PhanSo {
	public static long gcd(long a, long b) {
		if(b==0) {
			return a;
		}
		return gcd(b,a%b);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		PS ps=new PS();
		ps.setTs(sc.nextLong());
		ps.setMs(sc.nextLong());
		ps.tg();
		System.out.println(ps.getTs() + "/" + ps.getMs());
		sc.close();
	}
}
