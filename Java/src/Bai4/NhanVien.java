package Bai4;

public abstract class NhanVien {
	private String name;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public abstract double getBonus();
}
