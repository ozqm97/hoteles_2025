package com.contravel.data;

public class DataView {

	private boolean showBtnNext = true;
	private boolean redirect = false;
	private String messageRedirect;
	public boolean isShowBtnNext() {
		return showBtnNext;
	}
	public void setShowBtnNext(boolean showButtonNext) {
		this.showBtnNext = showButtonNext;
	}
	public boolean isRedirect() {
		return redirect;
	}
	public void setRedirect(boolean redirect) {
		this.redirect = redirect;
	}
	public String getMessageRedirect() {
		return messageRedirect;
	}
	public void setMessageRedirect(String messageRedirect) {
		this.messageRedirect = messageRedirect;
	}
}
