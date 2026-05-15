package core;

import java.util.*;

public class LopHocPhan1 {
	private static class HP{
		private String ma,ten;
		private String nhom;
		private String gv;
		public HP(String ma, String ten, String nhom, String gv) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.nhom = nhom;
			this.gv = gv;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		List<HP> list=new ArrayList<>();
		Map<String, String> map=new HashMap<String, String>();
		for(int i=1;i<=n;i++) {
			HP hp=new HP(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine());
			map.put(hp.ma, hp.ten);
			list.add(hp);
		}
		Collections.sort(list,new Comparator<HP>() {

			@Override
			public int compare(HP o1, HP o2) {
				return o1.nhom.compareTo(o2.nhom);
			}
		});
		int m=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=m;i++) {
			String s=sc.nextLine();
			
			System.out.printf("Danh sach nhom lop mon %s:\n",map.get(s));
			for(HP item:list) {
				if(item.ma.equals(s)) {
					
				System.out.println(item.nhom+" "+item.gv);
				}
			}
		}
		sc.close();
	}
}

