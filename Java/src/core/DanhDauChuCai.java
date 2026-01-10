package core;

import java.util.*;

public class DanhDauChuCai {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s=sc.nextLine();
		Set<Character> set=new HashSet<Character>();
		for(char c : s.toCharArray()) {
			set.add(c);
		}
		System.out.println(set.size());
		sc.close();
	}
}
