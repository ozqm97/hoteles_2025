package com.contravel.lang;

public enum UserRoleEnum {
	TYPE_ADMIN, TYPE_AGENCIA_ADMIN, TYPE_DESARROLLO, TYPE_USUARIO_CONTRAVEL,TYPE_USUARIO_AGENCIA;
	
	public static UserRoleEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("ADMIN")){
				return TYPE_ADMIN;
			}else if(tipo.equals("AGENCIA_ADMIN")){
				return TYPE_AGENCIA_ADMIN;
			}else if(tipo.equals("DESARROLLO")){
				return TYPE_DESARROLLO;
			}else if(tipo.equals("USER_CONTRAVEL")){
				return TYPE_USUARIO_CONTRAVEL;
			}else if(tipo.equals("USUARIO_AGENCIA")){
				return TYPE_USUARIO_AGENCIA;
			}
		}
		return null;
	}
	
	public String toString(){
		switch(this){
			case TYPE_ADMIN : return "ADMIN";
			case TYPE_AGENCIA_ADMIN : return "AGENCIA_ADMIN";
			case TYPE_DESARROLLO : return "DESARROLLO";
			case TYPE_USUARIO_CONTRAVEL : return "USER_CONTRAVEL";
			case TYPE_USUARIO_AGENCIA : return "USUARIO_AGENCIA";
			default : return "USUARIO_AGENCIA";
		}
	}
	
	public String getName(){
		switch(this){
			case TYPE_ADMIN : return "ADMIN";
			case TYPE_AGENCIA_ADMIN : return "AGENCIA_ADMIN";
			case TYPE_DESARROLLO : return "DESARROLLO";
			case TYPE_USUARIO_CONTRAVEL : return "USER_CONTRAVEL";
			case TYPE_USUARIO_AGENCIA : return "USUARIO_AGENCIA";
			default : return "USUARIO_AGENCIA";
		}
	}
}
