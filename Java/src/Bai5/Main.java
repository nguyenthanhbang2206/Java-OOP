package Bai5;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập:Viết code theo sơ đồ thiết kế (Document, Book, Email)
 **/

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("title:");
		String title = scanner.nextLine();
		System.out.println("So luong tac gia:");
		List<String> authors = new ArrayList<>();
		int n=scanner.nextInt();
		scanner.nextLine();
		for(int i=0;i<n;i++) {
			System.out.println("Ten tac gia: "+ (i+1));
			String name = scanner.nextLine();
			authors.add(name);
		}
		System.out.print("Nhập ngày (dd/MM/yyyy): ");
        String input = scanner.nextLine();
        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
             date = sdf.parse(input);  
            System.out.println("Ngày bạn nhập: " + sdf.format(date));
        } catch (ParseException e) {
            System.out.println("Sai định dạng ngày!");
        }
		Book book = new Book(title, authors,date);
		System.out.println(book);
		
		String sub=scanner.nextLine();
		int m=scanner.nextInt();
		scanner.nextLine();
		List<String> to = new ArrayList<>();
		for(int i=0;i<m;i++) {
			System.out.println("Ten nguoi nhan: "+ (i+1));
			String name = scanner.nextLine();
			to.add(name);
		}
		Email email = new Email(sub, to);
		System.out.println(email);
		
		scanner.close();
	}
}
