package com.contravel.db.daos;

public class NationalityVo  implements Comparable<NationalityVo>{

	private String CVE;
	private String DESCRIPCION;
	private String CVE_RS;
	private String CVE_HB;
	private String CVE_TT;
	private String CVE_HD;
	private Integer count = 0;
	public String getCVE() {
		return CVE;
	}
	public void setCVE(String cVE) {
		CVE = cVE;
	}
	public String getDESCRIPCION() {
		return DESCRIPCION;
	}
	public void setDESCRIPCION(String dESCRIPCION) {
		DESCRIPCION = dESCRIPCION;
	}
	public String getCVE_RS() {
		return CVE_RS;
	}
	public void setCVE_RS(String cVE_RS) {
		CVE_RS = cVE_RS;
	}
	public String getCVE_HB() {
		return CVE_HB;
	}
	public void setCVE_HB(String cVE_HB) {
		CVE_HB = cVE_HB;
	}
	public String getCVE_TT() {
		return CVE_TT;
	}
	public void setCVE_TT(String cVE_TT) {
		CVE_TT = cVE_TT;
	}
	public String getCVE_HD() {
		return CVE_HD;
	}
	public void setCVE_HD(String cVE_HD) {
		CVE_HD = cVE_HD;
	}
	
	@Override
	public String toString() {
		return DESCRIPCION;
	}
	
	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}
	
	@Override
	public int compareTo(NationalityVo o1) {
		return o1.getCount()-this.getCount();
	}
	
}
