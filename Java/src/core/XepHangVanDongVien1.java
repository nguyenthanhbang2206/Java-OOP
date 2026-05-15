package core;

import java.util.ArrayList;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class XepHangVanDongVien1 {
	private static class VDV implements Comparable<VDV>{
		private String ma,ten,ns,xp,dd;
		private int h,m,s, rank, priority;
		private long thuc, res;
		
		
		@Override
		public String toString() {
			return String.format("%s %s %02d:%02d:%02d 00:00:0%d %02d:%02d:%02d %d", ma,ten,getH(thuc),getM(thuc),getS(thuc),priority,getH(res),getM(res),getS(res),rank);
		}


		@Override
		public int compareTo(VDV o) {
			return Long.compare(this.res, o.res);
		}
	}
	public static int getH(long total) {
		int h=(int) (total/(3600));
		return h;
	}
	public static int getM(long total) {
		return (int) ((total%3600)/60);
	}
	public static int getS(long total) {
		return (int) (total-getH(total)*3600 - getM(total)*60);
	}
	

	public static void main(String[] args) throws ParseException {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		List<VDV> list=new ArrayList<>();
		for(int i=1;i<=t;i++) {
			VDV vdv=new VDV();
			vdv.ten=sc.nextLine();
			vdv.ns=sc.nextLine();
			vdv.xp=sc.nextLine();
			vdv.dd=sc.nextLine();
			vdv.ma=String.format("VDV%02d", i);
			SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss");
			Date xp=sdf.parse(vdv.xp);
			Date dd=sdf.parse(vdv.dd);
			long total=(dd.getTime()-xp.getTime())/1000;
	
			vdv.thuc=total;
			int nam=Integer.parseInt(vdv.ns.substring(6));
			if(2021-nam >=32) {
				vdv.priority=3;
			}else if(2021-nam>=25) {
				vdv.priority=2;
			}else if(2021-nam>=18) {
				vdv.priority=1;
			}else {
				vdv.priority=0;
			}
			vdv.res=vdv.thuc-vdv.priority;
			list.add(vdv);
		}
		Collections.sort(list);
		long max=list.get(0).res;
		list.get(0).rank=1;
		int currentRank=1;
		for(int i=1;i<list.size();i++) {
			currentRank++;
			if(list.get(i).res == list.get(i-1).res) {
				list.get(i).rank=list.get(i-1).rank;
			}else {
				list.get(i).rank=currentRank;
			}
			
		}
		
		Collections.sort(list,new Comparator<VDV>() {

			@Override
			public int compare(VDV o1, VDV o2) {
				return o1.ma.compareTo(o2.ma);
			}
		
		});
		for(VDV i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}


