package com.contravel.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Blob;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;

public class BasicFunctions {

	public static final Logger logger = Logger.getLogger(BasicFunctions.class);
	
	public static String addDaysToDateString(String datex, String format, int days) throws ParseException{
		DateFormat formatter = new SimpleDateFormat(format,new Locale("ES"));
		Date date = (Date)formatter.parse(datex); 
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.DAY_OF_MONTH, days );
		return formatter.format(cal.getTime());
	}
	
	public static Date getDatePlusDays(int days){
		Calendar cal = Calendar.getInstance();
		//cal.setTime(date);
		cal.add(Calendar.DAY_OF_MONTH, days );
		return cal.getTime();
	}
	
	public static Date addDaysToDate(Date datex, int days) throws ParseException{
		Calendar cal = Calendar.getInstance();
		cal.setTime(datex);
		cal.add(Calendar.DAY_OF_MONTH, days );
		return cal.getTime();
	}
	
	public static Date dateRemoveTime(Date datex) throws ParseException{
		DateFormat formatter = new SimpleDateFormat( "dd-MM-yyyy", new Locale("ES"));
		String date = formatter.format(datex);
		
		return (Date)formatter.parse(date);
	}
	
	public static Date stringToDate(String datex, String format) throws ParseException{
		DateFormat formatter = new SimpleDateFormat(format,new Locale("ES"));
		Date date = (Date)formatter.parse(datex);
		return date;
	}
	
	public static String dateToString(Date datex, String format) throws ParseException{

		DateFormat formatter = new SimpleDateFormat(format, new Locale("ES"));
		return formatter.format(datex);
	}
	
	public static String currentDayToString(String format) throws ParseException{
		
		Date datex = new Date(System.currentTimeMillis());

		DateFormat formatter = new SimpleDateFormat(format, new Locale("ES"));
		return formatter.format(datex);
	}
	
	public static String changeFormatDate(String datex, String currentFormat, String newFromat) throws ParseException{
		DateFormat formatter = new SimpleDateFormat(currentFormat,new Locale("ES"));
		Date date;
		date = (Date)formatter.parse(datex);
		
		DateFormat formatter2 = new SimpleDateFormat(newFromat, new Locale("ES"));
		return formatter2.format(date);
	}
	
	public static String formatNumber(String formato, Double number){
		DecimalFormat formatea = new DecimalFormat(formato);
		return formatea.format(number);
	}
	
	public static void main(String[] args) {
		//"aaaa-MMM-dd"
//		DateFormat formatter = new SimpleDateFormat("dd-MMM-yyyy",new Locale("ES"));
//		Date date;
//		try {
//			date = (Date)formatter.parse("11-Ago-2011");
//		
////			Calendar cal = Calendar.getInstance();
////			cal.setTime(date);
//			//cal.add(Calendar.DAY_OF_MONTH, days );
//			System.out.println(formatter.format(date));
//			
//			DateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd",Locale.getDefault());
//			System.out.println(formatter2.format(date));
//		} catch (ParseException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} 
	}
	
	public static String getString(ResultSet rs, String key, String def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getString(key);
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static String getStringNoNull(ResultSet rs, String key, String def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			String data = rs.getString(key);
			if(data!=null){
				return data;
			}else{
				return def;
			}
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static Blob getBlob(ResultSet rs, String key, Blob def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getBlob(key);
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static Character getChar(ResultSet rs, String key, Character def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			String  res=rs.getString(key);
			if (res!=null && res.length()>0)
				return res.charAt(0);
			else 
				return ' ';
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static Timestamp getTimestamp(ResultSet rs, String key, Timestamp def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getTimestamp(key);
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static Integer getInt(ResultSet rs, String key, Integer def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getInt(key);
		}
		catch (Exception exception) {
			return def;
		}
	}
	
	public static Long getLong(ResultSet rs, String key, Long def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getLong(key);
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static Float getFloat(ResultSet rs, String key, Float def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getFloat(key);
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static Double getDouble(ResultSet rs, String key, Double def) {
		if (rs == null || key == null) {
			return def;
		}
		try {
			return rs.getDouble(key);
		}
		catch (SQLException exception) {
			return def;
		}
	}
	
	public static String concat(Object[] fields, String separator) {
		StringBuilder stb = new StringBuilder();
		for(int x = 0; x < fields.length ; x++){
			if (x > 0) stb.append(separator);
			stb.append(fields[x]);
		}
		return stb.toString();
	}
	
	public static String concatRepeat(String text, String separator, int repetitions) {
		StringBuilder stb = new StringBuilder();
		for(int x = 0; x < repetitions ; x++){
			if (x > 0) stb.append(separator);
			stb.append(text);
		}
		return stb.toString();
	}
	
	public static Calendar toCalendar(long miliseconds) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(miliseconds);
		return calendar;
	}
	
	public static String format(String base, String... params){
		try{
			return String.format(base, params);
		}catch(Throwable t){
			logger.error("Format failure base :"+base+" err:"+t);
			return base;
		}
	}
	
	public static String insertCharacterForEveryNDistance(int distance, String original, char c){
	    StringBuilder sb = new StringBuilder();
	    if(original != null && !original.isEmpty()){
		    char[] charArrayOfOriginal = original.toCharArray();
		    for(int ch = 0 ; ch < charArrayOfOriginal.length ; ch++){
		        if(ch % distance == 0){
		            sb.append(c);
		        	sb.append(charArrayOfOriginal[ch]);
		        } else {
		            sb.append(charArrayOfOriginal[ch]);
		        }
		    }
	    }
	    return sb.toString();
	}
	
	public static String insertCharForEveryNDistance(int distance, String original, char c){
	    StringBuilder sb = new StringBuilder();
	    if(original != null && !original.isEmpty()){
		    char[] charArrayOfOriginal = original.toCharArray();
		    for(int ch = 0 ; ch < charArrayOfOriginal.length ; ch++){
		    	if(ch == 0){
		    		sb.append(charArrayOfOriginal[ch]);
		    	}else if(ch % distance == 0){
		            sb.append(c);
		        	sb.append(charArrayOfOriginal[ch]);
		        } else {
		            sb.append(charArrayOfOriginal[ch]);
		        }
		    }
	    }
	    return sb.toString();
	}
	
	public static String changeChars(String data, char character, int numCharsView){
		return StringUtils.overlay(data, StringUtils.repeat(character, data.length()-numCharsView), 0, data.length()-numCharsView);
	}

	public static String timeToString(long time, String format) {
		DateFormat formatter = new SimpleDateFormat(format, new Locale("ES"));
		//DateFormat formatter = new SimpleDateFormat(format);
		return formatter.format(time);
	}
	
	public static String changeStringDecimalFormat(String totalPrice){
		try{
			totalPrice = totalPrice.replaceAll("\\.", "");
			int tam = totalPrice.indexOf(",");
				if (tam >= 0) {
					//if (totalPrice.substring(tam, totalPrice.length()).length() <= 3) {
						totalPrice = totalPrice.replaceAll(",", "\\.");
						try{
							totalPrice = String.format("%.2f", new Double(totalPrice));
						}catch(Throwable t){
							logger.error("Error al convertir el formato de totalPrice:"+totalPrice);
						}
					//}
				}
		}catch (Exception e) {
			logger.error("Error al convertir a decimal totalPrice:"+totalPrice);
		}
		return totalPrice;
	}
	
	public static Integer stringToInteger(String data){
		return data == null || data.isEmpty()? 0:Integer.parseInt(data);
	}
	
	public static String changeFormatCurrencyToEuroFormat(String formatCurrency){
		formatCurrency = formatCurrency.replaceAll("\\.", ",");

		return formatCurrency;
	}
	
	public static String removeTildes(String input) {
		if(input == null) return input;
	    // Cadena de caracteres original a sustituir.
	    String original = "áéíóúÁÉÍÓÚ";
	    // Cadena de caracteres ASCII que reemplazar�n los originales.
	    String ascii = "aeiouAEIOU";
	    String output = input;
	    for (int i=0; i<original.length(); i++) {
	        // Reemplazamos los caracteres especiales.
	        output = output.replace(original.charAt(i), ascii.charAt(i));
	    }//for i
	    return output;
	}
	
	public static String convertBasicsChars(String input){
		if(input==null)return null;
		try{
			String proc = java.text.Normalizer.normalize(input,java.text.Normalizer.Form.NFD);
			StringBuilder sb = new StringBuilder();
			for (char c : proc.toCharArray()) {
			  if (Character.UnicodeBlock.of(c) == Character.UnicodeBlock.BASIC_LATIN) {
			    sb.append(c);
			  }
			}
			return sb.toString();
		}catch(Exception e){
			logger.debug(input,e);
		}
		return input;
	}
	
	public static String removeWords(String input, String[] wordsKey) {
		if(input == null) return input;
		String remplazo = "";
		int i = -1;

		String output = "";
		String texto = input.toUpperCase();
	    for (String word: wordsKey) {
	        //output = output.replaceFirst(" "+word+" ", "");
	    	i = texto.indexOf(word);
	        if(i != -1){
	        	output = texto.substring(0, i);
				output = output + remplazo;
				output = output.trim();
				output = output + texto.substring(i + word.length());
				texto = output;
	        }
	    }
	    return texto;
	}
	
	public static String replaceWords(String input, String word, String replace) {
		if(input == null) return input;
		int i = -1;

		String output = "";
		String texto = input;
        //output = output.replaceFirst(" "+word+" ", "");
    	i = texto.indexOf(word);
        if(i != -1){
        	output = texto.substring(0, i);
			output = output + replace;
			output = output + texto.substring(i + word.length());
			texto = output;
        }
	    return texto;
	}
	
	public static int daysBetweenDatesFloor(Date date1, Date date2){
		long dif = (date2.getTime()-date1.getTime());
		double d = (date2.getTime()-date1.getTime())/(1000f*24*60*60);
		int round = (int)Math.floor((date2.getTime()-date1.getTime())/(1000f*24*60*60));
		return Math.abs(round);
	}
	
	/***se usa para fechas sin horas:minutos:segundos*/
	public static int daysBetweenDatesRound(Date date1, Date date2){
//		long dif = (date1.getTime()-date2.getTime());
//		System.out.println((date2.getTime()-date1.getTime())/(1000f*24*60*60));
		
		return Math.abs((int)Math.round((date2.getTime()-date1.getTime())/(1000f*24*60*60)));
	}
	
	public static boolean equals(String a, String b) {
		return (compareTo(a, b) == 0);
	}
	
	public static int compareTo(String a, String b) {
		if (a == b) {
			return 0;
		}
		if (a == null) {
			return -1;
		}
		if (b == null) {
			return 1;
		}
		return a.compareTo(b);
	}
	
	public static double getDecimal(int numeroDecimales,double decimal){
		if(decimal != 0.0){
			decimal = decimal*(java.lang.Math.pow(10, numeroDecimales));
			decimal = java.lang.Math.round(decimal);
			decimal = decimal/java.lang.Math.pow(10, numeroDecimales);
		}
		return decimal;  
	}
	
	 /**Permite convertir el campo PARAMETROS de la tabla DAP_OPEREJECUTADAS en un mapa parametro-valor del comando tuxedo*/
	 public static HashMap<String, String> stringToMap(String parametros){
	  HashMap<String, String> mapa = new HashMap<String, String>();
	  String parejas[] = parametros.split("\\|\\|");
	  for(String pareja:parejas){
	   if (pareja.length()>0){
	    String llaves_valores[]=pareja.split("==");
	    mapa.put(llaves_valores[0].trim(), llaves_valores.length ==1 ? null : llaves_valores[1].trim());
	   }
	  }
	  return mapa;
	 }
	 
	 /**Permite convertir el campo PARAMETROS en un mapa parametro-valor*/
	 public static HashMap<String, String> stringToMapPams(String parametros,String splitChar, String igualChar){
	  HashMap<String, String> mapa = new HashMap<String, String>();
	  String parejas[] = parametros.split(splitChar);
	  for(String pareja:parejas){
	   if (pareja.length()>0){
	    String llaves_valores[]=pareja.split(igualChar,2);
	    mapa.put(llaves_valores[0].trim(), llaves_valores.length ==1 ? null : llaves_valores[1].trim());
	   }
	  }
	  return mapa;
	 }
	 
	 public static boolean existSpecialCharacter(String input){
		 String original = "áàäéèëíìïóòöúùuÁÀÄÉÈËÍÌÏÓÒÖÚÙÜçÇ";
		 String output = input;
		 for (int i=0; i<original.length(); i++) {
	        // Reemplazamos los caracteres especiales.
	         if(output.contains(original.charAt(i)+"")){
	        	 return true;
	         }
	    }//for i
		    return false;
	 }

	 public static String removeSpecialCharacter(String input) {
		    // Cadena de caracteres original a sustituir.
		    String original = "áàäéèëíìïóòöúùuÁÀÄÉÈËÍÌÏÓÒÖÚÙÜçÇ";
		    // Cadena de caracteres ASCII que reemplazar�n los originales.
		    String ascii = "aaaeeeiiiooouuuAAAEEEIIIOOOUUUcC";
		    String output = input;
		    for (int i=0; i<original.length(); i++) {
		        // Reemplazamos los caracteres especiales.
		        output = output.replace(original.charAt(i), ascii.charAt(i));
		    }//for i
		    return output;
	}
	 
	public static boolean validateMail(String email){
		Pattern p = Pattern.compile("^[\\w-]+(\\.[\\w-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
		Matcher m = p.matcher(email);
		if (m.find()){
			return true;
		}else{
			return false;
		}
	}
	
	public static boolean isNumber(String dato){
		if(dato == null || dato.isEmpty()){
			return false;
		}
		int i = 0;
		
		if(dato.charAt(0) == '-'){
			if(dato.length() > 1){
				i++;
			}else{
				return false;
			}
		}
		
		for(;i < dato.length(); i++){
			if(!Character.isDigit(dato.charAt(i))){
				return false;
			}
		}
		return true;
	}
	
	public static String sha256Hex(String key) throws NoSuchAlgorithmException{
		MessageDigest md = MessageDigest.getInstance("SHA-256");
		
		byte[] digest = md.digest(key.getBytes());
		
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < digest.length; i++) {
			sb.append(Integer.toString((digest[i] & 0xff) + 0x100, 16).substring(1));
		}
		
		return sb.toString();
	}
	
	public static String stripNonValidXMLCharacters(String in){
		Pattern p =  Pattern.compile("[^\\u0009\\u000A\\u000D\\u0020-\\uD7FF\\uE000-\\uFFFD\\u10000-\\u10FFF]+"); 
		String returnContent = p.matcher(in).replaceAll("");
		return returnContent;
	}
}
