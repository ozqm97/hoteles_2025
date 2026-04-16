package com.contravel.data.safekey.RetrievePayer;

import com.google.gson.annotations.SerializedName;

public class Authentication {
	@SerializedName("3ds")
	private _3DSecure _3dSecure;
	@SerializedName("3ds1")
	private _3DSecureV1 _3dSecureV1;
	@SerializedName("3ds2")
	private _3DSecureV2 _3dSecureV2;
	private String payerInteraction;
	private Redirect redirect;
	private String redirectHtml;
	private String version;
	
	public _3DSecure get_3dSecure() {
		return _3dSecure;
	}
	public void set_3dSecure(_3DSecure _3dSecure) {
		this._3dSecure = _3dSecure;
	}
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
	public String getPayerInteraction() {
		return payerInteraction;
	}
	public void setPayerInteraction(String payerInteraction) {
		this.payerInteraction = payerInteraction;
	}
	public Redirect getRedirect() {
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
		return "Authentication [_3dSecure=" + _3dSecure + ", _3dSecureV1=" + _3dSecureV1 + ", _3dSecureV2="
				+ _3dSecureV2 + ", payerInteraction=" + payerInteraction + ", redirect=" + redirect + ", redirectHtml="
				+ redirectHtml + ", version=" + version + "]";
	}
	
}
