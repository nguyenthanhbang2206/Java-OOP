package core;

import java.util.Scanner;
import java.util.Stack;

public class KiemTraDayNgoacDung {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			String s=sc.next();
			boolean ok=false;
			Stack<Character> st=new Stack<Character>();
			for(char c: s.toCharArray()) {
				if(c=='{' || c=='['||c=='(') {
					st.add(c);
				}else {
					if(st.empty()) {
						ok=true;
						System.out.println("NO");
						break;
					}else  {
						char top=st.peek();
						if(c=='}' && top!='{') {
							ok=true;
							System.out.println("NO");break;
						}else if(c==']' && top!='[') {
							ok=true;
							System.out.println("NO");break;
						}
						else if(c==')' && top!='(') {
							ok=true;
							System.out.println("NO");break;
						}else {
							st.pop();
						}
					}
				}
			}
			if(!ok) {
				System.out.println("YES");
			}
		}
		sc.close();
	}
}
