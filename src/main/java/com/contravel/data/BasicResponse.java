package com.contravel.data;

public class BasicResponse {
	private Integer code = 99;
	private String desc;
	
	public BasicResponse(){
	}
	
	public BasicResponse(Integer code, String desc) {
		super();
		this.code = code;
		this.desc = desc;
	}
	public Integer getCode() {
		return code;
	}
	public void setCode(Integer code) {
		this.code = code;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}

}
