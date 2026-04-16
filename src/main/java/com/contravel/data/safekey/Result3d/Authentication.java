package com.contravel.data.safekey.Result3d;

import com.google.gson.annotations.SerializedName;

public class Authentication {
	@SerializedName("3ds1")
	private _3DSecureV1	_3dSecureV1;
	@SerializedName("3ds2")
	private _3DSecureV2 _3dSecureV2;
	private String acceptVersions;
	private String channel;
	private String purpose;
	private Redirect redirect;
	private String redirectHtml;
	private String version;
	
	public _3DSecureV1 get_3dSecureV1() {
		return _3dSecureV1;
	}

	public void set_3dSecureV1(_3DSecureV1 _3dSecureV1) {
		this._3dSecureV1 = _3dSecureV1;
	}
	
	public _3DSecureV2 get_3dSecureV2() {
		return _3dSecureV2;
	}

	public void set_3dSecureV2(_3DSecureV2 _3dSecureV2) {
		this._3dSecureV2 = _3dSecureV2;
	}

	public String getAcceptVersions() {
		return acceptVersions;
	}

	public void setAcceptVersions(String acceptVersions) {
		this.acceptVersions = acceptVersions;
	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public Redirect getRedirect() {
		if(redirect == null) {
			redirect = new Redirect();
		}
		return redirect;
	}

	public void setRedirect(Redirect redirect) {
		this.redirect = redirect;
	}

	public String getRedirectHtml() {
		return redirectHtml;
	}

	public void setRedirectHtml(String redirectHtml) {
		this.redirectHtml = redirectHtml;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Override
	public String toString() {
		return "Authentication [_3dSecureV1=" + _3dSecureV1 + ", _3dSecureV2=" + _3dSecureV2 + ", acceptVersions="
				+ acceptVersions + ", channel=" + channel + ", purpose=" + purpose + ", redirect=" + redirect
				+ ", redirectHtml=" + redirectHtml + ", version=" + version + "]";
	}

	public class Redirect {
		private Customized customized;

		public Customized getCustomized() {
			if (customized == null) {
				customized = new Customized();
			}
			return customized;
		}

		public void setCustomized(Customized customized) {
			this.customized = customized;
		}

		public class Customized {
			@SerializedName("3DS")
			private _3DS _3ds;

			public _3DS get_3ds() {
				if (_3ds == null) {
					_3ds = new _3DS();
				}
				return _3ds;
			}

			public void set_3ds(_3DS _3ds) {
				this._3ds = _3ds;
			}

			public class _3DS {
				private String methodPostData;
				private String methodUrl;
				public String getMethodPostData() {
					return methodPostData;
				}
				public void setMethodPostData(String methodPostData) {
					this.methodPostData = methodPostData;
				}
				public String getMethodUrl() {
					return methodUrl;
				}
				public void setMethodUrl(String methodUrl) {
					this.methodUrl = methodUrl;
				}
				@Override
				public String toString() {
					return "_3DS [methodPostData=" + methodPostData + ", methodUrl=" + methodUrl + "]";
				}
				
			}

			@Override
			public String toString() {
				return "Customized [_3ds=" + _3ds + "]";
			}
		}

		@Override
		public String toString() {
			return "Redirect [customized=" + customized + "]";
		}	
	}
	
}
