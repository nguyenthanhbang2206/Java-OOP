package File;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Đọc ghi đối tượng
 **/
public class DocGhiDoiTuong {
	private static class Sv implements Serializable{
	    private String code;
	    private String name;
	    public Sv(String code, String name) {
	        this.code = code;
	        this.name = name;
	    }
	    public String getCode() { return code; }
	    public String getName() { return name; }
	    @Override
	    public String toString() {
	        return code + " , " + name;
	    }
	}
	private static void view() {
        List<Sv> list = read();
        if (list.isEmpty()) {
            System.out.println("List rong");
        } else {
            System.out.println("\n------------ Danh sach student ---------------");
            for (Sv s : list) {
                System.out.println(s);
            }
        }
    }
	private static List<Sv> read() {
        File file = new File("students.dat");
        if (!file.exists()) {
        	return new ArrayList<>();
        }
        try (ObjectInputStream o = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Sv>) o.readObject();
        } catch (Exception e) {
        	e.printStackTrace();
        	return new ArrayList<>();
        }
    }
	private static void append(Scanner sc) {
        List<Sv> list = read();
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter code: ");
            String code = sc.nextLine();
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            list.add(new Sv(code, name));
        }
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("students.dat"))) {
            o.writeObject(list);
        } catch (IOException e) {
        	e.printStackTrace();
        } 
    }
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t;
        while(true){
            System.out.println("\n===== Student Menu =====");
            System.out.println("1. View students in the file students.dat");
            System.out.println("2. Append list of students to the file");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            t = sc.nextInt();
            sc.nextLine(); 
            if(t==1) {
            	view();
            }else if(t==2) {
            	append(sc);
            }else if(t==3) {
            	break;
            }
       
        } 

        sc.close();
	}
}
