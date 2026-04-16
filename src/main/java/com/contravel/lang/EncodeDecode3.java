package com.contravel.lang;

import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;

public class EncodeDecode3 {
	
	
	
	public static void main(String[] args) {

        String secretKey = "0123456789123456"; //llave para encriptar datos
		
		
		EncodeDecode3 decode = new EncodeDecode3();
		String enc = decode.encriptar("This is a test message.");
		
		//String enc = decode.encriptar("hola",secretKey);
		System.out.println(enc);
		
		String des = decode.desencriptar(enc,secretKey);
		
		System.out.println(des);
		
	}
	
	
	
//	public String base64Encode(String token) {
//
//		 String encoded = Base64.encode(token.getBytes(Charset.forName("UTF-8")));
//	    
//	    return encoded;
//	}
//	
//	public String base64Encode(byte[] data) {
//		 String encoded = Base64.encode(data);
//	    return encoded;
//	}
//
//
//	public String base64Decode(String token) {
//		byte[] decodedBytes = Base64.decode(token);
//	    return new String(decodedBytes, Charset.forName("UTF-8"));
//	    
//	}
//	
//	public byte[] base64DecodeBytes(String token) {
//		byte[] decodedBytes = Base64.decode(token);
//		return decodedBytes;
//	    
//	}

	public SecretKeySpec generateKey(IvParameterSpec ivspec){
		try {
			KeyGenerator keygen = KeyGenerator.getInstance("AES");
			
			keygen.init(128);
			Key key = keygen.generateKey();
		 
			SecretKeySpec keyspec = new SecretKeySpec(key.getEncoded(), "AES");
			
			return keyspec;
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	
	public byte[] md5(String input) throws NoSuchAlgorithmException {
	    MessageDigest md = MessageDigest.getInstance("MD5");
	    byte[] messageDigest = md.digest(input.getBytes());
	    //BigInteger number = new BigInteger(1, messageDigest);
	    return messageDigest;
	}
	
	public String encriptar(String texto){
		
		try{
			
			String iv = "0123456789123456";
			
			SecretKeySpec   key = new SecretKeySpec(iv.getBytes("UTF-8"), "AES");
			IvParameterSpec ivs  = new IvParameterSpec(iv.getBytes("UTF-8"));

			Cipher cipher = Cipher.getInstance("AES/CFB8/NoPadding");
			cipher.init(Cipher.ENCRYPT_MODE, key, ivs);

			byte[] output = cipher.doFinal(texto.getBytes());

			String signature = Base64.encodeBase64String(output);
			
			return signature;
			
		} catch (Exception ex) {
	    	System.out.println("Error al encriptar");
	    }
		return "";
	}
 
    public String desencriptar(String textoEncriptado, String secretKey){
 
        String base64EncryptedString = "";
 
        try {
        	Cipher cipher;
        	byte[] decrypted;
        	
        	String iv = "0123456789123456";
			IvParameterSpec ivspec = new IvParameterSpec(iv.getBytes());
        	
        	SecretKeySpec keyspec = generateKey(ivspec);
        	 
        	cipher = Cipher.getInstance("AES/CBC8/NoPadding");
        	cipher.init(Cipher.DECRYPT_MODE, keyspec, ivspec);
        	decrypted = cipher.doFinal(Base64.decodeBase64(textoEncriptado));
        	
        	base64EncryptedString = new String(decrypted, "UTF-8");
        	
 
        } catch (Exception ex) {
        	System.out.println("Error al desencriptar  ");
        }
        return base64EncryptedString;
    }
    
    private byte[] hexToBytes(String hex) {
    	  String HEXINDEX = "0123456789abcdef";
    	  int l = hex.length() / 2;
    	  byte data[] = new byte[l];
    	  int j = 0;
    	 
    	  for (int i = 0; i < l; i++) {
    	    char c = hex.charAt(j++);
    	    int n, b;
    	 
    	    n = HEXINDEX.indexOf(c);
    	    b = (n & 0xf) << 4;
    	    c = hex.charAt(j++);
    	    n = HEXINDEX.indexOf(c);
    	    b += (n & 0xf);
    	    data[i] = (byte) b;
    	  }
    	 
    	  return data;
    	}
    	 
}
