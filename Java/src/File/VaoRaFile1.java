package File;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Vào ra file - exercise 1
 **/
public class VaoRaFile1 {
	public static void main(String[] args) {
		try {
			double sum=0.0;
			Scanner sc = new Scanner(new File("input.txt"));
			int dem=0;
			while(sc.hasNextDouble()) {
				dem++;
				if(dem==6) {
					break;
				}
				double x = sc.nextDouble();
				System.out.println(x);
				sum+=x;
			}
			System.out.println(sum);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
}
