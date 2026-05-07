package core;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class TinhCuocDienThoaiCoDinh1 {
	private static class TT{
		String ma,ten;
		long cuoc;
	}
	private static class TB{
		String ma, tp;
		int phut;
		long tra;
	}
	public static void main(String[] args) throws ParseException {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		Map<String, TT> map=new HashMap();
		for(int i=1;i<=n;i++) {
			TT x=new TT();
			sc.nextLine();
			x.ma=sc.nextLine();
			x.ten=sc.nextLine();
			x.cuoc=sc.nextLong();
			map.put(x.ma, x);
		}
		int m=sc.nextInt();
		List<TB> list=new ArrayList<TinhCuocDienThoaiCoDinh1.TB>();
		for(int i=1;i<=m;i++) {
			String ma=sc.next();
			String start=sc.next();
			String end=sc.next();
			SimpleDateFormat sdf=new SimpleDateFormat("HH:mm");
			Date d1=sdf.parse(start);Date d2=sdf.parse(end);
			int sum = (d2.getHours()*60+d2.getMinutes()) - (d1.getHours()*60+d1.getMinutes());
			
			

			TB tb=new TB();
			tb.ma=ma;
			if(ma.startsWith("0")) {
				TT tt=map.get(ma.substring(1,3));
				long cuoc=tt.cuoc;
				tb.phut = sum;
				tb.tp=tt.ten;
				tb.tra = cuoc * tb.phut;
			}else {
				long cuoc=800;
				tb.phut = (int)Math.ceil((double)(sum/3.0));
				tb.tp="Noi mang";
				tb.tra = cuoc * tb.phut;
			}
			list.add(tb);
		}
		
		for(TB i:list) {
			System.out.println(i.ma+" "+i.tp+" "+i.phut+" "+i.tra);
		}
		
		sc.close();
	}
}

