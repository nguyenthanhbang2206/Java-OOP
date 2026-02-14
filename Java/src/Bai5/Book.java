package Bai5;

import java.util.Date;
import java.util.List;

public class Book extends Document{
	private String title;
	public String getTitle() {
		return title;
	}
	
	public Book() {
		super();
	}

	
	public Book(String title) {
		super();
		this.title = title;
	}

	public Book(String title, List<String> authors, Date date) {
		super(authors, date);
		this.title = title;
	}

	@Override
	public String toString() {
		return "Book [title=" + title + ", getTitle()=" + getTitle() + ", getAuthors()=" + getAuthors() + ", getDate()="
				+ getDate() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	
	
	


	
}
