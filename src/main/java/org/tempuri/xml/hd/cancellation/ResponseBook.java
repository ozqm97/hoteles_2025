package org.tempuri.xml.hd.cancellation;

public class ResponseBook {
	private Book book;
	private Error error;
	public Book getBook() {
		return book;
	}
	public void setBook(Book book) {
		this.book = book;
	}
	public Error getError() {
		return error;
	}
	public void setError(Error error) {
		this.error = error;
	}
	@Override
	public String toString() {
		return "ResponseBook [book=" + book + ", error=" + error + "]";
	}

	
}
