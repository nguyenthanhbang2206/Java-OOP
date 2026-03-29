package core;

import java.util.*;

public class BangKeNhapKhoSapXepTheoChietKhau {
	private static class Lh implements Comparable<Lh>{
		private String ten,ma;
		private int sl;
		private long gia,tck,tt;
		public Lh(String ma, String ten, int sl, long gia) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.sl = sl;
			this.gia = gia;
		}
		@Override
		public String toString() {
			return String.format("%s %s %d %d", ma,ten,tck,tt);
		}
		@Override
		public int compareTo(Lh o) {
			return (int) (o.tck-this.tck);
		}
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		List<Lh> list=new ArrayList<>();
		Map<String, Integer> map=new HashMap<>();
		for(int i=0;i<n;i++) {
			sc.nextLine();
			String ten=sc.nextLine();
			int sl=sc.nextInt();
			long gia=sc.nextLong();
			
			String kt="";
			String ma;
			int cnt=0;
			for(String x: ten.split("\\s+")) {
				cnt++;
				if(cnt==3) {
					break;
				}
				kt+=x.substring(0,1).toUpperCase();
			}
			if(map.containsKey(kt)) {
				map.put(kt, map.get(kt) + 1);
				ma=String.format("%s%02d", kt, map.get(kt));
			}else {
				map.put(kt, 1);
				ma=String.format("%s%02d", kt, 1);
			}
			Lh lh=new Lh(ma,ten,sl,gia);
			long tck;
			if(sl>10) {
				tck=(long)(gia*sl*0.05);
			}else if(sl >=8) {
				tck=(long)(gia*sl*0.02);
			}else if(sl >=5) {
				tck=(long)(gia*sl*0.01);
			}else  {
				tck=0;
			}
			lh.tck=tck;
			lh.tt=sl*gia-tck;
			list.add(lh);
			
		}
		Collections.sort(list);
		for(Lh i:list) {
			System.out.println(i);
		}
		
		sc.close();
	}
}

