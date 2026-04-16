package com.contravel.data.safekey.RetrievePay;

import com.google.gson.annotations.SerializedName;

public class Authentication {
	@SerializedName("3ds")
	private _3DSecureV1 _3DSecureV1;
	@SerializedName("3ds2")
	private _3DSecureV2 _3DSecureV2;
	private String transactionId;
	private String version;

	public _3DSecureV1 get_3DSecureV1() {
		if (_3DSecureV1 == null) {
			_3DSecureV1 = new _3DSecureV1();
		}
		return _3DSecureV1;
	}

	public void set_3DSecureV1(_3DSecureV1 _3dSecureV1) {
		_3DSecureV1 = _3dSecureV1;
	}

	public _3DSecureV2 get_3DSecureV2() {
		if (_3DSecureV2 == null) {
			_3DSecureV2 = new _3DSecureV2();
		}
		return _3DSecureV2;
	}

	public void set_3DSecureV2(_3DSecureV2 _3dSecureV2) {
		_3DSecureV2 = _3dSecureV2;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Override
	public String toString() {
		return "Authentication [_3DSecureV1=" + _3DSecureV1 + ", _3DSecureV2=" + _3DSecureV2 + ", transactionId="
				+ transactionId + ", version=" + version + "]";
	}

	public class _3DSecureV1 {
		private String acsEci;
		private String authenticationToken;
		private String transactionId;

		public String getAcsEci() {
			return acsEci;
		}

		public void setAcsEci(String acsEci) {
			this.acsEci = acsEci;
		}

		public String getAuthenticationToken() {
			return authenticationToken;
		}

		public void setAuthenticationToken(String authenticationToken) {
			this.authenticationToken = authenticationToken;
		}

		public String getTransactionId() {
			return transactionId;
		}

		public void setTransactionId(String transactionId) {
			this.transactionId = transactionId;
		}

		@Override
		public String toString() {
			return "_3DSecureV1 [acsEci=" + acsEci + ", authenticationToken=" + authenticationToken + ", transactionId="
					+ transactionId + "]";
		}
	}

	public class _3DSecureV2 {
		private String dsTransactionId;
		private String protocolVersion;
		private String transactionStatus;

		public String getDsTransactionId() {
			return dsTransactionId;
		}

		public void setDsTransactionId(String dsTransactionId) {
			this.dsTransactionId = dsTransactionId;
		}

		public String getProtocolVersion() {
			return protocolVersion;
		}

		public void setProtocolVersion(String protocolVersion) {
			this.protocolVersion = protocolVersion;
		}

		public String getTransactionStatus() {
			return transactionStatus;
		}

		public void setTransactionStatus(String transactionStatus) {
			this.transactionStatus = transactionStatus;
		}

		@Override
		public String toString() {
			return "_3DSecureV2 [dsTransactionId=" + dsTransactionId + ", protocolVersion=" + protocolVersion
					+ ", transactionStatus=" + transactionStatus + "]";
		}

	}

}
