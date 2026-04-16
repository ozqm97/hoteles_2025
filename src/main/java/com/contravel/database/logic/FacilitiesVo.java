package com.contravel.database.logic;


public class FacilitiesVo {

	private int idFacility;
	private int code;
	private int groupCode;
	private String typologyCode  ;
	private String description;
	private String descriptionGroup;
	
	public int getIdFacility() {
		return idFacility;
	}
	public void setIdFacility(int idFacility) {
		this.idFacility = idFacility;
	}
	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public int getGroupCode() {
		return groupCode;
	}
	public void setGroupCode(int groupCode) {
		this.groupCode = groupCode;
	}
	public String getTypologyCode() {
		return typologyCode;
	}
	public void setTypologyCode(String typologyCode) {
		this.typologyCode = typologyCode;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getDescriptionGroup() {
		return descriptionGroup;
	}
	public void setDescriptionGroup(String descriptionGroup) {
		this.descriptionGroup = descriptionGroup;
	}
	@Override
	public String toString() {
		return "FacilitiesVo [code=" + code + ", groupCode=" + groupCode
				+ ", typologyCode=" + typologyCode + ", description="
				+ description + ", descriptionCode=" + descriptionGroup + "]";
	}



}
