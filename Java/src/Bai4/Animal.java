package Bai4;

public interface Animal {
	default void sound() {
		System.out.println("animal");
	}
}