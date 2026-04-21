package core;

import java.util.Arrays;
import java.util.Scanner;

public class DanhSachDoiTuongSinhVien3 {
	private static class Sv implements Comparable<Sv>{
		private String ma, ten, lop, ns;
		private double gpa;
		public void chuanHoa() {
			String[] a=ten.split("\\s+");
			String res="";
			for(String i:a) {
				res+=i.substring(0,1).toUpperCase()+i.substring(1).toLowerCase()+" ";
			}
			ten= res.trim();
		}
		@Override
		public int compareTo(Sv o) {
			return Double.compare(o.gpa, this.gpa);
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		Sv[] a=new Sv[n];
		for(int i=0;i<n;i++) {
			sc.nextLine();
			a[i] = new Sv();
			if(i+1<10) {
				a[i].ma = "B20DCCN00"+(i+1);
			}else {
				a[i].ma = "B20DCCN0" + (i+1);
			}
			a[i].ten=sc.nextLine().trim();
			a[i].chuanHoa();
			a[i].lop = sc.next();
			a[i].ns = sc.next();
			a[i].gpa=sc.nextDouble();
			StringBuilder sb = new StringBuilder(a[i].ns);
			if(sb.charAt(1)=='/') {
				sb.insert(0, "0");
			}
			if(sb.charAt(4)=='/') {
				sb.insert(3, "0");
			}
			a[i].ns = sb.toString();
		}
		Arrays.sort(a);
		for(int i=0;i<n;i++) {
			System.out.print(a[i].ma+" "+a[i].ten+" "+a[i].lop+" "+ a[i].ns+" ");
			System.out.printf("%.2f", a[i].gpa);
			System.out.println();
		}
		
		
		sc.close();
	}
}



