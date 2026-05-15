package core;

import java.util.ArrayList;
import java.util.*;

public class XepHang {
	private static class KH{
		private int start, duration;

		public KH(int start, int duration) {
			super();
			this.start = start;
			this.duration = duration;
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		List<KH> list=new ArrayList<>();
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			list.add(new KH(sc.nextInt(),sc.nextInt()));
		}
		Collections.sort(list,new Comparator<KH>() {

			@Override
			public int compare(KH o1, KH o2) {
				return o1.start-o2.start;
			}
		});
		list.get(0).duration = list.get(0).start+list.get(0).duration;
		for(int i=1;i<list.size();i++) {

			if(list.get(i).start < list.get(i-1).duration) {
				list.get(i).start=list.get(i-1).duration;
			}
			list.get(i).duration=list.get(i).start+list.get(i).duration;
		}
		int sum=list.get(list.size()-1).duration;
		System.out.println(sum);
		sc.close();
	}
}
