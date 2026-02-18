package Bai5;

import java.util.ArrayList;
import java.util.List;

public class Email extends Document{
	private String subject;
	private List<String> to = new ArrayList<String>();
	
	public Email(String subject, List<String> to) {
		this.subject = subject;
		this.to = to;
	}
	public String getSubject() {
		return subject;
	}
	public List<String> getTo() {
		return to;
	}
	@Override
	public String toString() {
		return "Email [subject=" + subject + ", to=" + to + ", getSubject()=" + getSubject() + ", getTo()=" + getTo()
				+ ", getAuthors()=" + getAuthors() + ", getDate()=" + getDate() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	
}
