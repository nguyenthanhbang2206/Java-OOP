package core;

import java.util.*;

public class DayUuThe {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		while(t-->0) {
			List<Integer> list=new ArrayList<Integer>();
			String s=sc.nextLine();
			String[] a=s.split("\\s+");
			for(String i:a) {
				list.add(Integer.parseInt(i));
			}
			int cnt=0;
			for(Integer i:list) {
				if(i%2==0) {
					cnt++;
				}
			}
			if(list.size()%2==0 && cnt> (list.size()-cnt)) {
				System.out.println("YES");
			}else if(list.size()%2==1&&cnt<(list.size()-cnt)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
