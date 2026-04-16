package com.contravel.lang;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.axis.encoding.Base64;

public class EncodeDecode {
	
	
	
	public static void main(String[] args) {

        String secretKey = "llaveEncript"; //llave para encriptar datos
		
		
		EncodeDecode decode = new EncodeDecode();
		String enc = decode.encriptar("123Text019._passw-?+",secretKey);
		
		System.out.println(enc);
		
		String des = decode.desencriptar(enc,secretKey);
		
		System.out.println(des);
		
		System.out.println(decode.base64Decode("QUxGU1REUExOUi1FUElOVEVSMUVQQXV0b21hdGljTWFpbA=="));
		
		System.out.println(decode.base64Decode("TFhTVEVPVkRDLUFJTUFZT1JJU1QxQUlFeHRyYW5ldA=="));
		
//		ALFSTDNR-EPINTER1EPAutomaticMail
//		ALFSTDPLNR-EPINTER1EPAutomaticMail
//		
//		ALFSTDNR-EP INTER1EPAutomaticMail
//		[Habitacion id] - [Plan comida id]  [MarketId] [Contract]
		
		//DLXST-EP MAYORIST 1 EP Extranet
	}
	
	
	
	public String base64Encode(String token) {

		 String encoded = Base64.encode(token.getBytes(Charset.forName("UTF-8")));
	    
	    return encoded;
	}
	
	public String base64Encode(byte[] data) {
		 String encoded = Base64.encode(data);
	    return encoded;
	}


	public String base64Decode(String token) {
		byte[] decodedBytes = Base64.decode(token);
	    return new String(decodedBytes, Charset.forName("UTF-8"));
	    
	}
	
	public byte[] base64DecodeBytes(String token) {
		byte[] decodedBytes = Base64.decode(token);
		return decodedBytes;
	    
	}
	
    public String encriptar(String texto, String secretKey) {
    	 
        String base64EncryptedString = "";
 
        try {
 
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
            
            byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
 
            SecretKey key = new SecretKeySpec(keyBytes, "DESede");
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, key);
 
            byte[] plainTextBytes = texto.getBytes("utf-8");
            byte[] buf = cipher.doFinal(plainTextBytes);
            base64EncryptedString = base64Encode(buf);
 
        } catch (Exception ex) {
        	System.out.println("Error al encriptar");
        }
        return base64EncryptedString;
    }
 
    public String desencriptar(String textoEncriptado, String secretKey){
 
        String base64EncryptedString = "";
 
        try {
            byte[] message = base64DecodeBytes(textoEncriptado);
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
            byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
            SecretKey key = new SecretKeySpec(keyBytes, "DESede");
 
            Cipher decipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            decipher.init(Cipher.DECRYPT_MODE, key);
 
            byte[] plainText = decipher.doFinal(message);
 
            base64EncryptedString = new String(plainText, "UTF-8");
 
        } catch (Exception ex) {
        	System.out.println("Error al desencriptar");
        }
        return base64EncryptedString;
    }

}
