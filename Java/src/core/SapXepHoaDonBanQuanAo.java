package core;

import java.util.*;

public class SapXepHoaDonBanQuanAo {
	private static class SP{
		private String ma,ten;
		private int loai1,loai2;
		public SP(String ma, String ten, int loai1, int loai2) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.loai1 = loai1;
			this.loai2 = loai2;
		}
		
	}
	private static class HD{
		private String ma,ten;
		private long gg;
		private long tt;
		public HD(String ma, String ten, long gg, long tt) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.gg = gg;
			this.tt = tt;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<SP> list=new ArrayList<>();
		Map<String,Object> map=new HashMap<String, Object>();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			String ma=sc.nextLine();
			SP sp=new SP(ma,sc.nextLine(),sc.nextInt(),sc.nextInt());
			list.add(sp);
			map.put(ma,sp);
		}
		int m=sc.nextInt();
		List<HD> hds=new ArrayList<SapXepHoaDonBanQuanAo.HD>();
		for(int i=1;i<=m;i++) {
			String ma=sc.next();
			String maSP=ma.substring(0,2);
			int loai=Integer.parseInt(ma.substring(2));
			SP sp=(SP) map.get(maSP);
			int gia;
			if(loai==1) {
				gia=sp.loai1;
			}else {
				gia=sp.loai2;
			}
			int sl=sc.nextInt();
			long sum=sl*gia;
			long gg=0;
			if(sl>=150) {
				gg=(long) (0.5*sum);
			}else if(sl>=100){
				gg=(long)(0.3*sum);
			}else if(sl>=50){
				gg=(long)(0.15*sum);
			}
			long tt=sum-gg;
			hds.add(new HD(String.format("%s-%03d", ma,i), sp.ten,gg,tt));
		}
		Collections.sort(hds, new Comparator<HD>() {

			@Override
			public int compare(HD o1, HD o2) {
				return Long.compare(o2.tt, o1.tt);
			}
		});
		for(HD hd:hds) {
			System.out.println(hd.ma+" "+hd.ten+" "+hd.gg+" "+hd.tt);
		}
		sc.close();
	}
}
