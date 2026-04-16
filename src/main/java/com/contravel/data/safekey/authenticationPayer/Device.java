package com.contravel.data.safekey.authenticationPayer;

import com.google.gson.annotations.SerializedName;

public class Device {
	
	private String browser;
	private BrowserDetails browserDetails;
	private String timeZone;

	public String getBrowser() {
		return browser;
	}

	public void setBrowser(String browser) {
		this.browser = browser;
	}

	public BrowserDetails getBrowserDetails() {
		if (browserDetails == null) {
			browserDetails = new BrowserDetails();
		}
		return browserDetails;
	}

	public void setBrowserDetails(BrowserDetails browserDetails) {
		this.browserDetails = browserDetails;
	}

	public String getTimeZone() {
		return timeZone;
	}

	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	public static class BrowserDetails {
		@SerializedName("3DSecureChallengeWindowSize")
		private String _3DSecureChallengeWindowSize;
		private String acceptHeaders;
		private Integer colorDepth;
		private Boolean javaEnabled;
		private String language;
		private Integer screenHeight;
		private Integer screenWidth;
		private Integer timeZone;

		public String get_3DSecureChallengeWindowSize() {
			return _3DSecureChallengeWindowSize;
		}

		public void set_3DSecureChallengeWindowSize(String _3dSecureChallengeWindowSize) {
			_3DSecureChallengeWindowSize = _3dSecureChallengeWindowSize;
		}

		public String getAcceptHeaders() {
			return acceptHeaders;
		}

		public void setAcceptHeaders(String acceptHeaders) {
			this.acceptHeaders = acceptHeaders;
		}

		public Integer getColorDepth() {
			return colorDepth;
		}

		public void setColorDepth(Integer colorDepth) {
			this.colorDepth = colorDepth;
		}

		public Boolean getJavaEnabled() {
			return javaEnabled;
		}

		public void setJavaEnabled(Boolean javaEnabled) {
			this.javaEnabled = javaEnabled;
		}

		public String getLanguage() {
			return language;
		}

		public void setLanguage(String language) {
			this.language = language;
		}

		public Integer getScreenHeight() {
			return screenHeight;
		}

		public void setScreenHeight(Integer screenHeight) {
			this.screenHeight = screenHeight;
		}

		public Integer getScreenWidth() {
			return screenWidth;
		}

		public void setScreenWidth(Integer screenWidth) {
			this.screenWidth = screenWidth;
		}

		public Integer getTimeZone() {
			return timeZone;
		}

		public void setTimeZone(Integer timeZone) {
			this.timeZone = timeZone;
		}

	}

}
