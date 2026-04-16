package com.contravel.lang;

public enum HotelPlataformEnum {
	TYPE_TH, TYPE_BD, TYPE_RS,TYPE_HB, TYPE_TT, TYPE_LCI;
	
	public static HotelPlataformEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("TH")){
				return TYPE_TH;
			}else if(tipo.equals("BD")){
				return TYPE_BD;
			}else if(tipo.equals("RS")){
				return TYPE_RS;
			}else if(tipo.equals("HB")){
				return TYPE_HB;
			}else if(tipo.equals("TT")){
				return TYPE_TT;
			}else if(tipo.equals("LCI")){
				return TYPE_LCI;
			}
		}
		return null;
	}
	
	public static HotelPlataformEnum toEnum(Integer tipo){
		if(tipo!= null){
			if(tipo == 1){
				return TYPE_TH;
			}else if(tipo == 2){
				return TYPE_BD;
			}else if(tipo == 3){
				return TYPE_RS;
			}else if(tipo == 4){
				return TYPE_HB;
			}else if(tipo == 5){
				return TYPE_TT;
			}else if(tipo == 6){
				return TYPE_LCI;
			}
		}
		return null;
	}
	
	public String toString(){
		switch(this){
			case TYPE_TH : return "TH";
			case TYPE_BD : return "BD";
			case TYPE_RS : return "RS";
			case TYPE_HB : return "HB";
			case TYPE_TT : return "TT";
			case TYPE_LCI : return "LCI";
			default : return "";
		}
	}
	
	public int toInt(){
		switch(this){
			case TYPE_TH : return 1;
			case TYPE_BD : return 2;
			case TYPE_RS : return 3;
			case TYPE_HB : return 4;
			case TYPE_TT : return 5;
			case TYPE_LCI : return 6;
			default : return 0;
		}
	}
	
	public static HotelPlataformEnum toEnumName(String tipo){
		if(tipo!= null){
			if(tipo.equals("TransHotel")){
				return TYPE_TH;
			}else if(tipo.equals("HotelDo")){
				return TYPE_BD;
			}else if(tipo.equals("Restel")){
				return TYPE_RS;
			}else if(tipo.equals("HotelBeds")){
				return TYPE_HB;
			}else if(tipo.equals("TorTravel")){
				return TYPE_TT;
			}else if(tipo.equals("Lci")){
				return TYPE_LCI;
			}
		}
		return null;
	}
	
	public String getName(){
		switch(this){
			case TYPE_BD : return "HotelDo";
			case TYPE_TH : return "TransHotel";
			case TYPE_RS : return "Restel";
			case TYPE_HB : return "HotelBeds";
			case TYPE_TT : return "TorTravel";
			case TYPE_LCI : return "LCI";
			default : return "";
		}
	}
	
	public String getPlataformaImgMin(){
		switch(this){
			case TYPE_TH : return "";
			case TYPE_BD : return "/image/logo_hoteldo_min1.png";
			case TYPE_RS : return "/image/logo_restel_min2.png";
			case TYPE_HB : return "/image/logo-hotelbeds_min1.png";
			case TYPE_TT : return "/image/logo_tor_min.png";
			case TYPE_LCI : return "/image/logo_lci_min.png";
			default : return "";
		}
	}
	
	public String getPlataformaImgMed(){
		switch(this){
			case TYPE_TH : return "";
			case TYPE_BD : return "/image/logo_hoteldo_med.png";
			case TYPE_RS : return "/image/logo_restel_med.png";
			case TYPE_HB : return "/image/logo_hotelbeds_med.png";
			case TYPE_TT : return "/image/logo_tor_med.png";
			case TYPE_LCI : return "/image/logo_lci_med.png";
			default : return "";
		}
	}
	
	public String getPlataformaImgIco(){
		switch(this){
			case TYPE_TH : return "";
			case TYPE_BD : return "/image/logo_hoteldo_ico.png";
			case TYPE_RS : return "/image/logo_restel_ico.png";
			case TYPE_HB : return "/image/logo_hotelbeds_ico.png";
			case TYPE_TT : return "/image/logo_tor_ico.png";
			case TYPE_LCI : return "/image/logo_lci_ico.png";
			default : return "";
		}
	}
	
	public String getPlataformaImgConsulta(){
		switch(this){
			case TYPE_TH : return "";
			case TYPE_BD : return "/image/Hoteldoex.png";
			case TYPE_RS : return "/image/Restelex.png";
			case TYPE_HB : return "/image/HotelBedsex.png";
			case TYPE_TT : return "/image/Tortravelex.png";
			case TYPE_LCI : return "/image/Lci.png";
			default : return "";
		}
	}
	
	public String getEmailLogo(){
		switch(this){
			case TYPE_TH : return "";
			case TYPE_BD : return "/softw/app/contravel/plantillas/logo_hoteldo_med.png-logoprov@contravel";
			case TYPE_RS : return "/softw/app/contravel/plantillas/logo_restel_med.png-logoprov@contravel";
			case TYPE_HB : return "/softw/app/contravel/plantillas/logo_hotelbeds_med.png-logoprov@contravel";
			case TYPE_TT : return "/softw/app/contravel/plantillas/logo_tor_med.png-logoprov@contravel";
			case TYPE_LCI : return "/softw/app/contravel/plantillas/logo_lci_med.png-logoprov@contravel";
			default : return "";
		}
	}
	
	public String redirectPayment() {
		switch(this){
			case TYPE_TH : return "datosHuespedTor.jsf";
			case TYPE_BD : return "datosHuespedHdo.jsf";
			case TYPE_RS : return "datosHuespedRestel.jsf";
			case TYPE_HB : return "datosHuespedHbeds.jsf";
			case TYPE_LCI : return "datosHuespedLci.jsf";
			default : return "";
		}
	}
	
}
