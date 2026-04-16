package com.contravel.data;

import org.tempuri.xml.hd.book.request.RequestBook;

public class BookingRequestDo {

	private RequestBook book; 
	private String archivoInput;
	private String archivoOutput;
	public RequestBook getBook() {
		return book;
	}
	public void setBook(RequestBook book) {
		this.book = book;
	}
	public String getArchivoInput() {
		return archivoInput;
	}
	public void setArchivoInput(String archivoInput) {
		this.archivoInput = archivoInput;
	}
	public String getArchivoOutput() {
		return archivoOutput;
	}
	public void setArchivoOutput(String archivoOutput) {
		this.archivoOutput = archivoOutput;
	}
	@Override
	public String toString() {
		return "BookingRequestDo [book=" + book + ", archivoInput=" + archivoInput + ", archivoOutput=" + archivoOutput
				+ ", user=" +"]";
	}
	
	
}
