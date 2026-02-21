package BaiTap;

import java.util.Arrays;
import java.util.Scanner;

/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Vehicle Management System
 **/
public class VehicleManagementSystem {
		private static enum Color {
		    RED, BLUE, BLACK, WHITE, SILVER, GREEN, YELLOW
		}
	 	
	    private static class Vehicle {
	        private String vin;
	        private String manufacturer;
	        private int manufactureYear;
	        private double cost;
	        private Color color;

	        public Vehicle(String vin, String manufacturer, int manufactureYear, double cost, Color color) {
	            this.vin = vin;
	            this.manufacturer = manufacturer;
	            this.manufactureYear = manufactureYear;
	            this.cost = cost;
	            this.color = color;
	        }

	        public String getVin() {
	            return vin;
	        }

	        public String getManufacturer() {
	            return manufacturer;
	        }

	        public int getManufactureYear() {
	            return manufactureYear;
	        }

	        public double getCost() {
	            return cost;
	        }

	        public Color getColor() {
	            return color;
	        }

	        @Override
	        public String toString() {
	            return String.format("VIN: %s | Manufacturer: %s | Year: %d | Cost: %.2f | Color: %s",
	                    vin, manufacturer, manufactureYear, cost, color);
	        }
	    }
	    private static Vehicle[] vehicles = new Vehicle[100]; 
	    private static int count = 0;
	    private static Scanner sc = new Scanner(System.in);
	    private static void addVehicle() {
	        System.out.print("Nhập VIN: ");
	        String vin = sc.nextLine();
	        System.out.print("Nhập Manufacturer: ");
	        String manufacturer = sc.nextLine();
	        System.out.print("Nhập Manufacture Year: ");
	        int year = Integer.parseInt(sc.nextLine());
	        System.out.print("Nhập Cost: ");
	        double cost = Double.parseDouble(sc.nextLine());

	        System.out.println("Nhập Color: " + Arrays.toString(Color.values()));
	        while(true) {
				try {
					 	String colorInput = sc.nextLine().toUpperCase();
				        Color color = Color.valueOf(colorInput);
				        vehicles[count++] = new Vehicle(vin, manufacturer, year, cost, color);
				        break;
				} catch (Exception e) {
			        System.out.println("Màu không hợp lệ, vui lòng nhập lại!");
				}
			}
	       
	    }

	    private static void viewVehicles() {
	        if (count == 0) {
	            System.out.println("Chưa có vehicle\n");
	            return;
	        }
	        System.out.println("Danh sách vehicle:");
	        for (int i = 0; i < count; i++) {
	            System.out.println(vehicles[i]);
	        }
	        System.out.println("Tổng: " + count + "\n");
	    }

	    private static void searchVehicles() {
	        System.out.println("Tìm theo: 1. Manufacturer  2. Year  3. Cost  4. Color");
	        int choice = Integer.parseInt(sc.nextLine());

	        switch (choice) {
	            case 1:
	                System.out.print("Nhập Manufacturer: ");
	                String manu = sc.nextLine().toLowerCase();
	                for (int i = 0; i < count; i++) {
	                    if (vehicles[i].getManufacturer().toLowerCase().contains(manu)) {
	                        System.out.println(vehicles[i]);
	                    }
	                }
	                break;
	            case 2:
	                System.out.print("Nhập Year: ");
	                int year = Integer.parseInt(sc.nextLine());
	                for (int i = 0; i < count; i++) {
	                    if (vehicles[i].getManufactureYear() == year) {
	                        System.out.println(vehicles[i]);
	                    }
	                }
	                break;
	            case 3:
	                System.out.print("Nhập Cost: ");
	                double cost = Double.parseDouble(sc.nextLine());
	                for (int i = 0; i < count; i++) {
	                    if (vehicles[i].getCost() == cost) {
	                        System.out.println(vehicles[i]);
	                    }
	                }
	                break;
	            case 4:
	                System.out.print("Nhập Color: ");
	                String colorInput = sc.nextLine().toUpperCase();
	                Color color = Color.valueOf(colorInput);
	                for (int i = 0; i < count; i++) {
	                    if (vehicles[i].getColor() == color) {
	                        System.out.println(vehicles[i]);
	                    }
	                }
	                break;
	        }
	        System.out.println();
	    }

	    private static void searchRange() {
	        System.out.println("Tìm kiếm trong khoảng: 1. Manufacture year  2. Cost");
	        int choice = Integer.parseInt(sc.nextLine());

	        System.out.print("Từ: ");
	        double from = Double.parseDouble(sc.nextLine());
	        System.out.print("Đến: ");
	        double to = Double.parseDouble(sc.nextLine());

	        for (int i = 0; i < count; i++) {
	            if (choice == 1) {
	                int year = vehicles[i].getManufactureYear();
	                if (year >= from && year <= to) {
	                    System.out.println(vehicles[i]);
	                }
	            } else {
	                double cost = vehicles[i].getCost();
	                if (cost >= from && cost <= to) {
	                    System.out.println(vehicles[i]);
	                }
	            }
	        }
	        System.out.println();
	    }

	    private static void sortVehicles() {
	        System.out.println("Sắp xếp theo: 1. Manufacturer  2. Year  3. Cost  4. Color");
	        int choice = Integer.parseInt(sc.nextLine());

	        Arrays.sort(vehicles, 0, count, (v1, v2) -> {
	            switch (choice) {
	                case 1: return v1.getManufacturer().compareTo(v2.getManufacturer());
	                case 2: return Integer.compare(v1.getManufactureYear(), v2.getManufactureYear());
	                case 3: return Double.compare(v1.getCost(), v2.getCost());
	                case 4: return v1.getColor().compareTo(v2.getColor());
	            }
	            return 0;
	        });

	    }
	    public static void main(String[] args) {
	        while (true) {
	            System.out.println("=== Vehicle Management System ===");
	            System.out.println("1. Thêm vehicles");
	            System.out.println("2. Xem vehicles");
	            System.out.println("3. Tìm kiếm vehicles");
	            System.out.println("4. Tìm kiếm trong khoảng");
	            System.out.println("5. Sắp xếp vehicles");
	            System.out.println("6. Thoát");
	            System.out.print("Chọn: ");

	            int choice = Integer.parseInt(sc.nextLine());
	            switch (choice) {
	                case 1: addVehicle(); break;
	                case 2: viewVehicles(); break;
	                case 3: searchVehicles(); break;
	                case 4: searchRange(); break;
	                case 5: sortVehicles(); break;
	                case 6: System.exit(0);
	            }
	        }
	    }
}
