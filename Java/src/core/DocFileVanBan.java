package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DocFileVanBan {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(new File("data.in"));
		while(sc.hasNext()) {
			String s = sc.nextLine();
			System.out.println(s);
		}
		sc.close();
	}
}
