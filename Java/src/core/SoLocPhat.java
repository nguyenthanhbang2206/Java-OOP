package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.*;

public class SoLocPhat {
	public static List<String> res=new ArrayList<String>();
	public static Queue<String> q=new LinkedList<String>();
	public static void init() {
		q.add("6");q.add("8");
		while(!q.isEmpty()) {
			String t=q.poll();
			res.add(t);
			if(t.length() >16) {
				break;
			}
			q.add(t+"6");q.add(t+"8");
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		init();
		
		while(t-->0) {
			List<String> list=new ArrayList<>();
			int n=sc.nextInt();
			for(String i: res) {
				if(i.length() <=n) {
					list.add(i);
				}
			}
			Collections.reverse(list);
			System.out.println(list.size());
			for(String i:list) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
 		
		sc.close();
	}
}
