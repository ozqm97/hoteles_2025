package com.contravel.email; 
 
import java.util.HashMap; 
import java.util.Map; 
 
import javax.mail.PasswordAuthentication; 
 
public class SMTPAuthenticator extends javax.mail.Authenticator{ 
	 
	private String username; 
	 
	private String password; 
	 
	private static Map<String,SMTPAuthenticator> authMap; 
	 
	public static String MAIL_HOTELES = "Hoteles"; 
	 
	public boolean enableTLS_12; 
	 
	public static SMTPAuthenticator getInstance(String key) { 
		if (authMap == null) { 
			authMap = new HashMap<String, SMTPAuthenticator>(); 
			authMap.put(MAIL_HOTELES, new SMTPAuthenticator("hoteles@contravel.com.mx", "Medhot987*",true)); 
		} 
		return authMap.get(key); 
	} 
	 
	private SMTPAuthenticator(String user, String passw, boolean enableTLS_12){ 
		username = user; 
		password = passw; 
		this.enableTLS_12 = enableTLS_12; 
	} 
	 
    @Override 
    public PasswordAuthentication getPasswordAuthentication() 
    { 
        return new PasswordAuthentication(username, password); 
    } 
 
	public String getUsername() { 
		return username; 
	} 
 
	public void setUsername(String username) { 
		this.username = username; 
	} 
 
	public String getPassword() { 
		return password; 
	} 
 
	public void setPassword(String password) { 
		this.password = password; 
	} 
 
	public boolean isEnableTLS_12() { 
		return enableTLS_12; 
	} 
 
	public void setEnableTLS_12(boolean enableTLS_12) { 
		this.enableTLS_12 = enableTLS_12; 
	} 
} 

