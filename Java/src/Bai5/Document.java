package Bai5;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Document {
	private List<String> authors = new ArrayList<>();
    private Date date;

    public Document() {
		super();
	}

	public Document(List<String> authors, Date date) {
		super();
		this.authors = authors;
		this.date = date;
	}

	public List<String> getAuthors() {
        return authors;
    }

    public void addAuthor(String name) {
        authors.add(name);
    }

    public Date getDate() {
        return date;
    }
	
}
