package core;




import java.io.FileNotFoundException;
import java.util.*;

public class QuanLyBanHang2 {
	private static class Kh{
		private String ma,ten,gt,ns,dc;

		public Kh(int id, String ten, String gt, String ns, String dc) {
			super();
			this.ma = String.format("KH%03d", id);
			this.ten = ten;
			this.gt = gt;
			this.ns = ns;
			this.dc = dc;
		}
		
	}
	private static class Mh{
		private String ma,ten,dv;
		private int mua,ban;
		public Mh(int id, String ten, String dv, int mua, int ban) {
			super();
			this.ma = String.format("MH%03d", id);
			this.ten = ten;
			this.dv = dv;
			this.mua = mua;
			this.ban = ban;
		}
		
	}
	private static class Hd{
		private String ma;
		private String kh;
		private String mh;
		private int sl;
		private long ln,tt;
		public Hd(int id, String kh, String mh, int sl) {
			super();
			this.ma = String.format("HD%03d", id);
			this.kh = kh;
			this.mh = mh;
			this.sl = sl;
		}
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<Kh> khs=new ArrayList<>();
		List<Mh> mhs=new ArrayList<>();
		List<Hd> hds=new ArrayList<>();
		sc.nextLine();
		Map<String, Object> map=new HashMap<String, Object>();
		for(int i=1;i<=n;i++) {
			Kh kh=new Kh(i, sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine());
			khs.add(kh);
			map.put(kh.ma, kh);
		}
		int m=sc.nextInt();
		for(int i=1;i<=m;i++) {
			sc.nextLine();
			Mh mh=new Mh(i, sc.nextLine(),sc.nextLine(),sc.nextInt(),sc.nextInt());
			mhs.add(mh);
			map.put(mh.ma, mh);
		}
		int p=sc.nextInt();
		for(int i=1;i<=p;i++) {
			Hd hd = new Hd(i, sc.next(),sc.next(),sc.nextInt());
			String maKh=hd.kh;
			String maMh=hd.mh;
			Kh kh=(Kh) map.get(maKh);
			Mh mh=(Mh)map.get(maMh);
			long tt=hd.sl*mh.ban;
			hd.tt=tt;
			hd.ln=hd.tt-(hd.sl*mh.mua);
			hds.add(hd);
		}
		Collections.sort(hds, new Comparator<Hd>() {

			@Override
			public int compare(Hd o1, Hd o2) {
				return Long.compare(o2.ln, o1.ln);
			}
		});
		for(Hd hd:hds) {
			String maKh=hd.kh;
			String maMh=hd.mh;
			Kh kh=(Kh) map.get(maKh);
			Mh mh=(Mh)map.get(maMh);
			System.out.println(hd.ma+" "+kh.ten+" "+kh.dc+" "+mh.ten+	" "+hd.sl+" "+hd.tt+" "+hd.ln);
		}
		sc.close();		
	}
}


