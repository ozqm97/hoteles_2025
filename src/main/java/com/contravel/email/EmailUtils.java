package com.contravel.email;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class EmailUtils {
	
	private static EmailsDaoJdbc mailDao = new EmailsDaoJdbc();
	
	private static Pattern pat = Pattern.compile("\\[[A-Za-z0-9-_]+\\]");
	
	public static boolean errorMsg(String asunto, String msg){
		
		try{
			String emails = VariablesApp.getParameterInmediate("EMAIL_ERRORES");
			String emailr = VariablesApp.getParameterInmediate("EMAIL_NOTIFY");
			
			return mailDao.enviarEmail(emails, "", emailr, asunto, msg, "");
		
		}catch(Exception e){
			
			e.printStackTrace();
		}
		
		return false;
	}
	
	public static boolean errorXML(String asunto, String msg, String[] filePaths){
		
		try{
			String emails = VariablesApp.getParameterInmediate("EMAIL_ERRORES");
			String emailr = VariablesApp.getParameterInmediate("EMAIL_NOTIFY");
			
			String paths = filePaths != null ?BasicFunctions.concat(filePaths, ";"):null;
			
			return mailDao.enviarEmail(emails, "", emailr, asunto, msg, paths);
		
		}catch(Exception e){
			
			e.printStackTrace();
		}
		
		return false;
	}
	
	
	public static boolean emailMsg(String asunto, String msg, String to){
		
		try{
			
			return mailDao.enviarEmail(to, "", "", asunto, msg, "");
		
		}catch(Exception e){
			
			e.printStackTrace();
		}
		
		return false;
	}
	
	public static void replaceWordLines(List<String> lines, String find,String replace){

		for(int i = 0; i < lines.size(); i++){
			if(lines.get(i).contains(find)){
				 String newString = BasicFunctions.replaceWords(lines.get(i), find, replace);
				 
				 //lines.remove(i);
				 lines.set(i, newString);
				 
				break;
			}
		}
	}
	
	public static String replaceWordLine(String linea, Map<String, String> parametros){
		
		Matcher mat = pat.matcher(linea);
		
//		while (mat.find()) {
//			String field = mat.group();
//			String param = field.substring(1,field.length()-1);
//			linea = linea.replaceAll("\\["+param+"\\]", parametros.get(param)!=null?parametros.get(param):"");
//		}
		
		
		while (mat.find()) {
			String field = mat.group();
			String param = field.substring(1,field.length()-1);
			linea = BasicFunctions.replaceWords(linea, field, parametros.get(param)!=null?parametros.get(param):"");
		}
		
		return linea;
		
	}

}
