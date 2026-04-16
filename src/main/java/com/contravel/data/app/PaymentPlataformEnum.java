package com.contravel.data.app;

public enum PaymentPlataformEnum {
	SECURE_3D, CYBERSOURCE, PAYWORKS, AMEX, SAFE_KEY;
	
	public static PaymentPlataformEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("3D")){
				return SECURE_3D;
			}else if(tipo.equals("CS")){
				return CYBERSOURCE;
			}
			else if(tipo.equals("PW")){
				return PAYWORKS;
			}
			else if(tipo.equals("AX")){
				return AMEX;
			}
			else if(tipo.equals("SK")){
				return SAFE_KEY;
			}
		}
		return null;
	}
	
	public String getCode(){
		switch(this){
			case SECURE_3D : return "3D";
			case CYBERSOURCE : return "CS";
			case PAYWORKS : return "PW";
			case AMEX : return "AX";
			case SAFE_KEY : return "SK";
			default : return "";
		}
	}
	
	public String toString(){
		switch(this){
			case SECURE_3D : return "3D Secure";
			case CYBERSOURCE : return "Cybersource";
			case PAYWORKS : return "Payworks";
			case AMEX : return "Amex";
			case SAFE_KEY : return "SafeKey";
			default : return "";
		}
	}
}
