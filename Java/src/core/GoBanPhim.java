package core;

import java.util.Scanner;

public class GoBanPhim {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int idx=0;
		String res="";
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='<' &&res.equals("")) {
				continue;
			}
			if(s.charAt(i)=='>' &&res.equals("")) {
				continue;
			}
			if(s.charAt(i)=='<') {
				idx-=1;
				if(idx<0) {
					idx=0;
				}
			}else if(s.charAt(i)=='>') {
				idx+=1;
				if(idx>res.length()) {
					idx=res.length();
				}
			}else if(s.charAt(i)=='-') {
				
				StringBuilder sb=new StringBuilder(res);
				sb.deleteCharAt(idx-1);
				res=sb.toString();
				idx-=1;
			}else {
				res=res.substring(0,idx)+s.charAt(i)+res.substring(idx);
				idx+=1;
			}
		}
		System.out.println(res);
		sc.close();
	}
}
