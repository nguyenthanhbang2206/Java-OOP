package Bai3;

/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Viết hàm isStudentCodeValid
 **/

public class Regex {
	public static boolean isStudentCodeValid(String s) {
		if(s==null) {
			return false;
		}
		s=s.trim().toUpperCase();
		boolean valid = s.matches("^[A-Z]\\d{2}[A-Z]{4}\\d{3}$");
		return valid;
	}
	public static void main(String[] args) {
		System.out.println(isStudentCodeValid("B23DCCN600"));
		System.out.println(isStudentCodeValid("B23DCCN690"));
		System.out.println(isStudentCodeValid("B23DCCN980"));
		System.out.println(isStudentCodeValid("B23DC5N865"));

	}
}
