package com.contravel.data.safekey.RetrievePayer;

import com.google.gson.annotations.SerializedName;

public class Redirect {
	private Customized customized;
	private String domainName;
	
	public Customized getCustomized() {
		return customized;
	}

	public void setCustomized(Customized customized) {
		this.customized = customized;
	}
	

	public String getDomainName() {
		return domainName;
	}

	public void setDomainName(String domainName) {
		this.domainName = domainName;
	}

	@Override
	public String toString() {
		return "Redirect [customized=" + customized + ", domainName=" + domainName + "]";
	}

	public class Customized{
		@SerializedName("3DS")
		private _3DS _3ds;
		
		public _3DS get_3ds() {
			return _3ds;
		}

		public void set_3ds(_3DS _3ds) {
			this._3ds = _3ds;
		}

		@Override
		public String toString() {
			return "Customized [_3ds=" + _3ds + "]";
		}

		public class _3DS {
			private String acsUrl;
			private String cReq;
			
			public String getAcsUrl() {
				return acsUrl;
			}

			public void setAcsUrl(String acsUrl) {
				this.acsUrl = acsUrl;
			}

			public String getcReq() {
				return cReq;
			}

			public void setcReq(String cReq) {
				this.cReq = cReq;
			}

			@Override
			public String toString() {
				return "_3DS [acsUrl=" + acsUrl + ", cReq=" + cReq + "]";
			}
		}
	}
}
