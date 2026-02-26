package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class LietKeTuKhacNhau {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner scanner = new Scanner(new File("VANBAN.in"));
		Set<String> set=new TreeSet<String>();
		while(scanner.hasNext()) {
			String s=scanner.next().toLowerCase();
			set.add(s);
		}
		for(String s:set) {
			System.out.println(s);
		}
		scanner.close();
	}
}
