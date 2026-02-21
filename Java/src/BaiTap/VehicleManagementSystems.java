package BaiTap;

import java.util.Scanner;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Vehicle Management System
 **/
public class VehicleManagementSystems {
	private static class Vehicle{
		private String VIN, manufacturer, manufacturerYear;
		private long cost;
		private Color color;
		public Vehicle() {
			
		}
		public Vehicle(String vIN, String manufacturer, String manufacturerYear, long cost, Color color) {
			super();
			VIN = vIN;
			this.manufacturer = manufacturer;
			this.manufacturerYear = manufacturerYear;
			this.cost = cost;
			this.color = color;
		}
		public String getVIN() {
			return VIN;
		}
		public void setVIN(String vIN) {
			VIN = vIN;
		}
		public String getManufacturer() {
			return manufacturer;
		}
		public void setManufacturer(String manufacturer) {
			this.manufacturer = manufacturer;
		}
		public String getManufacturerYear() {
			return manufacturerYear;
		}
		public void setManufacturerYear(String manufacturerYear) {
			this.manufacturerYear = manufacturerYear;
		}
		public long getCost() {
			return cost;
		}
		public void setCost(long cost) {
			this.cost = cost;
		}
		public Color getColor() {
			return color;
		}
		public void setColor(Color color) {
			this.color = color;
		}
		
	}
	private static enum Color{
		BLUE, GREEN, RED, PINK, BLACK, PURPLE, YELLOW
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vehicle[] a=new Vehicle[100];
		int n=0;
		while(true) {
			System.out.println("\n===== MENU =====");
	        System.out.println("1. Nhập list vehicle");
	        System.out.println("2. In list vehicle");
	        System.out.println("0. Thoát");
			int tc=sc.nextInt();
			if(tc==1) {
				System.out.println("Nhập số lượng xe:");
				n=sc.nextInt();
				sc.nextLine();
				
				for(int i=0;i<n;i++) {
					
					a[i]=new Vehicle();
					System.out.println("Nhập vehicle "+(i+1)+" :");
					System.out.println("Nhập VIN:");
					a[i].VIN=sc.nextLine();
					System.out.println("Nhập manufacturer:");
					a[i].manufacturer=sc.nextLine();
					System.out.println("Nhập manufacturerYear:");
					a[i].manufacturerYear=sc.nextLine();
					System.out.println("Nhập cost:");
					a[i].cost=sc.nextLong();
					sc.nextLine();
					System.out.println("Nhập color (BLUE, GREEN, RED, PINK, BLACK, PURPLE, YELLOW):");
					while(true) {
						try {
							a[i].color=Color.valueOf(sc.nextLine().toUpperCase());
							break;
						} catch (Exception e) {
					        System.out.println("Màu không hợp lệ, vui lòng nhập lại!");
						}
					}
				}
			}else if(tc==2) {
				for(int i=0;i<n;i++) {
					System.out.println(a[i].VIN+" "+a[i].manufacturer+" "+a[i].manufacturerYear+" "+a[i].cost+" "+a[i].color.toString());
				}
			}else if (tc==0) {
				break;
			}
		}
		sc.close();
	}
}
