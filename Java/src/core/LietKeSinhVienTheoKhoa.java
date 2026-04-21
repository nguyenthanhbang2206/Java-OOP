package core;




import java.util.*;

public class LietKeSinhVienTheoKhoa {
	private static class Sv{
		private String ma,ten,lop,mail;

		public Sv(String ma, String ten, String lop, String mail) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.lop = lop;
			this.mail = mail;
		}

		
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		List<Sv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(new Sv(sc.nextLine().trim(),sc.nextLine().trim(),sc.nextLine().trim(),sc.nextLine().trim()));
		}
		int q=sc.nextInt();
		while(q-->0) {
			String khoa=sc.next();
			System.out.println("DANH SACH SINH VIEN KHOA "+khoa+":");
			for(Sv i:list) {
				if(i.lop.substring(1,3).equals(khoa.substring(2))){
					System.out.println(i.ma+" "+i.ten+" "+i.lop+" "+i.mail);
				}
			}
		
		}
		
		sc.close();
	}
}


