package Bai6;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
MSV: B23DCCN066
Họ và tên: Nguyễn Thanh Bằng
Bài tập:antique shop
 **/
abstract class AntiqueItem {
    protected String name;
    protected double price;

    public AntiqueItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return name + " "+ price;
    }
}

class Vase extends AntiqueItem {
    private String material;

    public Vase(String name, double price, String material) {
        super(name, price);
        this.material = material;
    }

    public String getMaterial() {
		return material;
	}

	@Override
    public String toString() {
        return "Vase: " + super.toString() + " Material: " + material;
    }
}

class Statue extends AntiqueItem {
    private double weight;

    public Statue(String name, double price, double weight) {
        super(name, price);
        this.weight = weight;
    }

    
    public double getWeight() {
		return weight;
	}


	@Override
    public String toString() {
        return "Statue: " + super.toString() + " Weight: " + weight + "kg";
    }
}

class Painting extends AntiqueItem {
    private String artist;

    public Painting(String name, double price, String artist) {
        super(name, price);
        this.artist = artist;
    }

    
    public String getArtist() {
		return artist;
	}



	@Override
    public String toString() {
        return "Painting: " + super.toString() + " Artist: " + artist;
    }
}

class AntiqueShop {
    private List<AntiqueItem> inventory = new ArrayList<>();

    public void addItem(AntiqueItem item) {
        inventory.add(item);
    }

    public AntiqueItem searchItem(String name) {
        for (AntiqueItem item : inventory) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void showInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            for (AntiqueItem item : inventory) {
                System.out.println(item);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntiqueShop shop = new AntiqueShop();

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Vase");
            System.out.println("2. Add Statue");
            System.out.println("3. Add Painting");
            System.out.println("4. Show Inventory");
            System.out.println("5. Search Item");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1: 
                    System.out.print("Enter name: ");
                    String vName = sc.nextLine();
                    System.out.print("Enter price: ");
                    double vPrice = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter material: ");
                    String material = sc.nextLine();
                    shop.addItem(new Vase(vName, vPrice, material));
                    break;

                case 2: 
                    System.out.print("Enter name: ");
                    String sName = sc.nextLine();
                    System.out.print("Enter price: ");
                    double sPrice = sc.nextDouble();
                    System.out.print("Enter weight: ");
                    double weight = sc.nextDouble();
                    sc.nextLine();
                    shop.addItem(new Statue(sName, sPrice, weight));
                    break;

                case 3: 
                    System.out.print("Enter name: ");
                    String pName = sc.nextLine();
                    System.out.print("Enter price: ");
                    double pPrice = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter artist: ");
                    String artist = sc.nextLine();
                    shop.addItem(new Painting(pName, pPrice, artist));
                    break;

                case 4:
                    shop.showInventory();
                    break;

                case 5:
                    System.out.print("Enter item name to search: ");
                    String search = sc.nextLine();
                    AntiqueItem found = shop.searchItem(search);
                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("Item not found.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
