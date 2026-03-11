package File;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập: Vào ra file
 **/
public class VaoRaFile {
	private static List<Employee> arr = new ArrayList<>();
	private static class Employee{
		private String code;
	    private String name;
	    private double salary;

	    public Employee(String code, String name, double salary) {
	        this.code = code;
	        this.name = name;
	        this.salary = salary;
	    }

	    public String getCode() {
	        return code;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getSalary() {
	        return salary;
	    }

	    public void setSalary(double salary) {
	        this.salary = salary;
	    }

	    @Override
	    public String toString() {
	        return code + "," + name + "," + salary;
	    }
	}
	private static void save() {
		try(PrintWriter printWriter = new PrintWriter(new File("employees.txt"))){
			for (Employee i : arr) {
            	printWriter.println(i);
            }
		}catch (Exception e) {
        	e.printStackTrace();
		}  
	}
	private static void add(Scanner sc) {
        System.out.print("Nhap ma: ");
        String code = sc.nextLine();
        System.out.print("Nhap ten: ");
        String name = sc.nextLine();
        System.out.print("Nhap luong: ");
        double salary = sc.nextDouble();
        sc.nextLine(); 
        arr.add(new Employee(code, name, salary));
    }

	private static void remove(Scanner sc) {
	    System.out.print("Nhap ma can xoa: ");
	    String code = sc.nextLine();
	    Employee del = null;
	    for (Employee i : arr) {
	        if (i.getCode().equalsIgnoreCase(code)) {
	            del = i;
	            break;
	        }
	    }
	    if (del != null) {
	        arr.remove(del);
	    } else {
	        System.out.println("Khong tim thay.");
	    }
	}

	 private static void promote(Scanner sc) {
        System.out.print("Nhap ma: ");
        String code = sc.nextLine();
        for (Employee i : arr) {
            if (i.getCode().equalsIgnoreCase(code)) {
                System.out.print("Nhap so tang: ");
                double x = sc.nextDouble();
                sc.nextLine();
                i.setSalary(i.getSalary() + x);
                return;
            }
        }
        System.out.println("Khong tim thay");
	 }
	 private static void print() {
        if (arr.isEmpty()) {
            System.out.println("Arr rong");
            return;
        }
        System.out.println("\n--- Danh sach employee ---");
        for (Employee i : arr) {
            System.out.println(i);
        }
	 }
	private static void read() {
        File file = new File("employees.txt");
        if (!file.exists()) {
            System.out.println("Khong tim thay file");
            return;
        }

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] s = line.split(",");
                if (s.length == 3) {
                    String code = s[0].trim();
                    String name = s[1].trim();
                    double salary = Double.parseDouble(s[2].trim());
                    arr.add(new Employee(code, name, salary));
                }
            }
        } catch (Exception e) {
        	e.printStackTrace();
        }
	}
	public static void main(String[] args) {
	    
	    Scanner sc = new Scanner(System.in);
        int t;
        read();
        while(true) {
        
            System.out.println("\n===== Employee Management Menu =====");
            System.out.println("1. Adding new employee");
            System.out.println("2. Removing employee.");
            System.out.println("3. Promoting the salary of an employee.");
            System.out.println("4. Listing employee details.");
            System.out.println("5. Save the list to file");
            System.out.println("6. Quit");
            System.out.print("Enter your choice: ");
            t = sc.nextInt();
            sc.nextLine(); 
            if(t==1)
            {
            	add(sc);
            }
            else if(t==2)
            {
            	remove(sc);
            }
            else if(t==3) {
            	 promote(sc);
            }
            else if(t==4) {
            	 print();
            }
            else if(t==5) {
            	save();
            }else {
            	break;
            }
        } 
	    sc.close();
	}

	
}
