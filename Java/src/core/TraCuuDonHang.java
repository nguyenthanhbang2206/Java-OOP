package core;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TraCuuDonHang {
	private static class DonHang{
		private String name, code;
		private BigDecimal price, quantity;
		public DonHang(String name, String code, BigDecimal price, BigDecimal quantity) {
			super();
			this.name = name;
			this.code = code;
			this.price = price;
			this.quantity = quantity;
		}
		
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<DonHang> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			sc.nextLine();
			DonHang x=new DonHang(sc.nextLine(), sc.nextLine(), sc.nextBigDecimal(), sc.nextBigDecimal());
			list.add(x);
		}
		for(DonHang i : list) {
			System.out.print(i.name+" "+i.code+" "+i.code.substring(1,4) +" ");
			BigDecimal giamGia = i.code.charAt(i.code.length()-1) == '1'? i.price.multiply(i.quantity).multiply(BigDecimal.valueOf(0.5)) : i.price.multiply(i.quantity).multiply(BigDecimal.valueOf(0.3));
			System.out.println(giamGia.stripTrailingZeros().toPlainString() + " " + (i.quantity.multiply(i.price).subtract(giamGia).stripTrailingZeros().toPlainString()));
		}
		sc.close();
	}
}
