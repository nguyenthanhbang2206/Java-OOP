package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.*;

public class DanhSachKhanhHangTrongFile {
	private static class KH{
		private String ma,ten,gt, ns,dc;
		
	}
	private static String chuanHoa(String ten) {
		String[] a=ten.split("\\s+");
		String res="";
		for(String i: a) {
			res+=i.substring(0,1).toUpperCase()+i.substring(1).toLowerCase()+" ";
		}
		return res.trim();
	}
	private static String chuanHoaNS(String ns) throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Date date = sdf.parse(ns);
		return new SimpleDateFormat("dd/MM/yyyy").format(date);
	}
	public static void main(String[] args) throws FileNotFoundException, ParseException {
		Scanner sc=new Scanner(new File("KHACHHANG.in"));
		List<KH> list=new ArrayList<>();
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			KH kh=new KH();
			kh.ten=chuanHoa(sc.nextLine().trim());
			kh.gt=sc.nextLine().trim();
			kh.ns=chuanHoaNS(sc.nextLine().trim());
			kh.dc=sc.nextLine();
			kh.ma = String.format("KH%03d", i);
			list.add(kh);
		}
		Collections.sort(list,new Comparator<KH>() {

			@Override
			public int compare(KH o1, KH o2) {
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				try {
					Date d1=sdf.parse(o1.ns);Date d2=sdf.parse(o2.ns);
					return d1.compareTo(d2);
				} catch (ParseException e) {
					e.printStackTrace();
				}
				return 0;
				
			}
		});
		for(KH kh:list) {
			System.out.println(kh.ma+" "+kh.ten+" "+kh.gt+" "+kh.dc+" "+kh.ns);
		}
		sc.close();
	}
}
