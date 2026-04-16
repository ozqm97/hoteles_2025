package com.contravel.data;

public enum TipoPagoEnum {

	TYPE_VISA, TYPE_MC, TYPE_AX, TYPE_CONFIRM, TYPE_CREDIT, TYPE_TERMINAL;
	
	public static TipoPagoEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("VISA")){
				return TYPE_VISA;
			}else if(tipo.equals("MC")){
				return TYPE_MC;
			}else if(tipo.equals("AMEX")){
				return TYPE_AX;
			}else if(tipo.equals("TARJETA_VISA")){
				return TYPE_VISA;
			}else if(tipo.equals("TARJETA_MC")){
				return TYPE_MC;
			}else if(tipo.equals("TARJETA_AX")){
				return TYPE_AX;
			}else if(tipo.equals("CONFIRMACION")){
				return TYPE_CONFIRM;
			}else if(tipo.equals("CREDITO")){
				return TYPE_CREDIT;
			}else if(tipo.equals("PC")){
				return TYPE_CREDIT;
			}else if(tipo.equals("PD")){
				return TYPE_CONFIRM;
			}else if(tipo.equals("DT")){
				return TYPE_CONFIRM;
			}else if(tipo.equals("TBANCARIA")){
				return TYPE_TERMINAL;
			}else if(tipo.equals("CASH")){
				return TYPE_CONFIRM;
			}
		}
		return null;
	}
	
	public String getDescripcion(){
		switch(this){
			case TYPE_VISA : return "Tarjeta Visa";
			case TYPE_MC : return "Tarjeta Master Card";
			case TYPE_AX : return "American Express";
			case TYPE_CONFIRM : return "Deposito/Transferencia";
			case TYPE_CREDIT : return "Crédito";
			case TYPE_TERMINAL : return "Terminal Contravel";
			default : return "";
		}
	}
	
	public String getDescripcionEmail(){
		switch(this){
			case TYPE_VISA : return "TPV BANCARIA";
			case TYPE_MC : return "TPV BANCARIA";
			case TYPE_AX : return "TPV AMEX";
			case TYPE_CONFIRM : return "CASH";
			case TYPE_CREDIT : return "CREDITO";
			case TYPE_TERMINAL : return "TBANCARIA";
			default : return "";
		}
	}
	
	public String getDescVista(){
		switch(this){
			case TYPE_VISA : return "VISA";
			case TYPE_MC : return "MC";
			case TYPE_AX : return "AMEX";
			case TYPE_CONFIRM : return "CASH";
			case TYPE_CREDIT : return "CREDIT";
			case TYPE_TERMINAL : return "TBANCARIA";
			default : return "";
		}
	}
}
