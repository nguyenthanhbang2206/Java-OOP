package Bai3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Viết chương trình StudentManager
 **/
public class Main {
	
	private static class Student {
		private String code, fullName;
		private boolean gender;
		private double mark;
		private Date dob;
		public Student() {
			super();
		}
		public Student(String code) {
			this.code = code;
		}
		public Student(String code, String fullName, boolean gender, double mark) {
			super();
			this.code = code;
			this.fullName = fullName;
			this.gender = gender;
			this.mark = mark;
		}
	
		public String getCode() {
			return code;
		}
	
		public void setCode(String code) {
			this.code = code;
		}
	
		public String getFullName() {
			return fullName;
		}
	
		public void setFullName(String fullName) {
			this.fullName = fullName;
		}
	
		public boolean isGender() {
			return gender;
		}
	
		public void setGender(boolean gender) {
			this.gender = gender;
		}
	
		public double getMark() {
			return mark;
		}
	
		public void setMark() {
			Random random = new Random();
			this.mark = random.nextDouble(10.0);
		}
	
		
		@Override
		public String toString() {
			return "Student [code=" + code + ", fullName=" + fullName + ", gender=" + gender + ", mark=" + mark + ", dob="
					+ dob + "]";
		}
		public void input() throws ParseException {
			Scanner sc = new Scanner(System.in);
			System.out.println("Nhập code:");
			this.code = sc.nextLine();
			System.out.println("Nhập tên:");
			this.fullName = sc.nextLine();
			System.out.println("Nhập giới tính:");
			this.gender = sc.nextBoolean();
			System.out.println("Nhập điểm:");
			 this.mark = sc.nextDouble();
			 sc.nextLine();
				System.out.println("Nhập ngày sinh:");
			String inputDob = sc.nextLine();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		    this.dob= sdf.parse(inputDob);  
		}
		public void edit() {
			Scanner sc = new Scanner(System.in);
			System.out.println("Nhập tên mới: ");
			this.fullName = sc.nextLine();
		}
		public void toUpperFullName() {
			this.fullName = fullName.toUpperCase();
		}
		
		
	}

	public static void main(String[] args) throws ParseException {
		Scanner sc=new Scanner(System.in);
		Student student = new Student();
		while(true) {
				System.out.println("\n===== MENU =====");
	            System.out.println("1. Nhập thông tin sinh viên");
	            System.out.println("2. Sửa tên sinh viên");
	            System.out.println("3. Viết hoa tên sinh viên");
	            System.out.println("4. Random lại điểm");
	            System.out.println("5. In thông tin sinh viên");
	            System.out.println("6. Thoát");
	            System.out.print("Chọn: ");
			int tc=sc.nextInt();
			if(tc==1) {
				sc.nextLine();
				student.input();
			}else if(tc == 2) {
				sc.nextLine();
				student.edit();
			}else if(tc==3) {
				student.toUpperFullName();
			}else if(tc==4) {
				student.setMark();
			}else if(tc==5) {
				System.out.println(student);
			}else if(tc==6) {
				break;
			}
		}
		sc.close();
	}
}
