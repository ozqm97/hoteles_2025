package com.contravel.lang;


import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.axis.encoding.Base64;

public class EncodeDecode2 {
	
	
	
	public static void main(String[] args) {

        String secretKey = "llaveEncript"; //llave para encriptar datos
		
		
		EncodeDecode2 decode = new EncodeDecode2();
		String enc = decode.encriptar("Text019._passw",secretKey);
		System.out.println(enc);
		
		String des = decode.desencriptar(enc,secretKey);
		
		System.out.println(des);
		
		String encript = decode.encryptTest("Text019._passw",secretKey);
		System.out.println(encript);
		
		System.out.println(decode.desencryptTest(encript, secretKey));
		
		System.out.println(decode.base64Encode("Text019._passw"));
		
		System.out.println(decode.encryptMessage("Text019._passw"));
		
		System.out.println(decode.base64Decode(decode.encryptMessage("Text019._passw")));
		
		System.out.println(decode.encrypt("Text019._passw",secretKey));
		
		System.out.println(decode.decrypt(decode.encrypt("Text019._passw",secretKey),secretKey));
		
		
		System.out.println(decode.base64Encode("I'm Persian."));
		
		System.out.println(decode.base64Decode(decode.base64Encode("abcdefghdfbudget01")));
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
	
//	public static byte[] encryptPkcs12(String text,KeyPair keypair,Cipher cipher) {
//	    byte[] cipherText = null;
//	    try {
//	        cipher.init(Cipher.ENCRYPT_MODE, keypair.getPrivate() );
//	        cipherText = cipher.doFinal(text.getBytes());
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return cipherText;
//	 }
//	public static String decryptPkcs12(byte[] cipherBytes,KeyPair keypair,Cipher cipher) {
//	    try {
//	       cipher.init(Cipher.DECRYPT_MODE, keypair.getPublic());
//	       byte[] newMD = cipher.doFinal(cipherBytes);
//	       String plainStr = new String(newMD, "UTF8");
//	       return plainStr;
//	    } catch (GeneralSecurityException e) {
//	        throw new RuntimeException(e);
//	    } catch (UnsupportedEncodingException e) {
//	        throw new RuntimeException(e);
//	    }
//	 }
	
	
    public String encriptar(String texto, String secretKey) {
    	 
        String base64EncryptedString = "";
 
        try {
 
            //MessageDigest md = MessageDigest.getInstance("MD5");
            //byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
            //byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
        	
        	byte[] keyBytes = Arrays.copyOf(secretKey.getBytes("utf-8"), 24);
        	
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
              
            byte[] keyBytes = Arrays.copyOf(secretKey.getBytes("utf-8"), 24);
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
    
    
    public String encryptTest(String message,String secretKey ) {
    	try{
	        final MessageDigest messageDigest = MessageDigest.getInstance("md5");  
	        
	        final byte[] passwordDigest = messageDigest.digest(secretKey.getBytes("utf-8"));  
	        final byte[] keyBytes = paddKeyString(passwordDigest);
	        final Cipher cipher = Cipher.getInstance("DESede/CBC/PKCS5Padding");  
	        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(keyBytes, "DESede"), new IvParameterSpec(new byte[8]));  
	        final byte[] encryptedText = cipher.doFinal(message.getBytes("utf-8"));  
	        return base64Encode(encryptedText); 
	    } catch (Exception ex) {
	    	System.out.println("Error al encriptar");
	    }
    	return "";
    }
    
    public String desencryptTest(String textoEncriptado,String secretKey ) {
    	try{
    		String base64EncryptedString = "";
    		byte[] message = base64DecodeBytes(textoEncriptado);
    		MessageDigest md = MessageDigest.getInstance("MD5");
    		
    		 final byte[] passwordDigest = md.digest(secretKey.getBytes("utf-8"));  
    		 
    		 final byte[] keyBytes = paddKeyString(passwordDigest);
    		 
    		 SecretKey key = new SecretKeySpec(keyBytes, "DESede"); 
	        
	        final Cipher decipher = Cipher.getInstance("DESede/CBC/PKCS5Padding");
	        
	        decipher.init(Cipher.ENCRYPT_MODE,key, new IvParameterSpec(new byte[8]));
	        
	        byte[] plainText = decipher.doFinal(message);
	        
	        base64EncryptedString = new String(plainText, "UTF-8"); 
	        
	        return base64EncryptedString; 
	    } catch (Exception ex) {
	    	System.out.println("Error al encriptar");
	    }
    	return "";
    }
      
    private byte[] paddKeyString(final byte[] message) {  
	     final byte[] keyBytes = Arrays.copyOf(message, message.length+8); 
	     int pos = message.length;
	        for (int index = 0; index < 8;) {
	         keyBytes[pos++] = keyBytes[index++];  
	        }  
	     return keyBytes;
    }
    
    public String encryptMessage(String message) {
    	try{
    		byte[] bityes = message.getBytes();
	        final byte[] keyBytes = paddKeyString(bityes);
	        
	        return base64Encode(keyBytes);
	        
	    } catch (Exception ex) {
	    	System.out.println("Error al encriptar "+ex.getMessage());
	    	
	    }
    	return "";
    }
    
    
    
    public String encriptAES(){
    
    	try{
		    String key = "test";
		    String in = "ijzLe/2WgbaP+n3YScQSgQ==";
		    
		    MessageDigest md = MessageDigest.getInstance("MD5");
			
			 final byte[] passwordDigest = md.digest(key.getBytes("utf-8"));  
		
		    SecretKeySpec skeySpec = new SecretKeySpec(passwordDigest, "AES");
		
		    Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
		    cipher.init(Cipher.DECRYPT_MODE, skeySpec);
		
		    byte[] encryptedByteArray = base64DecodeBytes(in);
		    
		    
		    byte[] decryptedByteArray = cipher.doFinal(encryptedByteArray);
		    
		    String decryptedData = new String(decryptedByteArray, "UTF-8"); 
		    //String decryptedData = new String(Base64.decode(decryptedByteArray, 0));
		    return decryptedData;
		    
	    } catch (Exception ex) {
	    	System.out.println("Error al encriptar "+ex.getMessage());
	    	
	    }
	    
	    return "";
    }
    
    

    public String encrypt(String strToEncrypt, String key)
    {
        try
        {
        	//String cleartext = padRight(strToEncrypt, strToEncrypt.length()+(16-(strToEncrypt.length()%16)));
//        	byte[] keyBytes = key.getBytes("utf-8");
//		    MessageDigest md = MessageDigest.getInstance("MD5");
//			
//			 final byte[] passwordDigest = md.digest(key.getBytes("utf-8")); 
			 
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            final SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            final String encryptedString = base64Encode(cipher.doFinal(strToEncrypt.getBytes()));
            return encryptedString;
        }
        catch (Exception e)
        {
           e.printStackTrace();
        }
        return null;

    }

    public String decrypt(String strToDecrypt, String key)
    {
        try
        {
        	
        	byte[] keyBytes = key.getBytes("utf-8");
        	
//        	MessageDigest md = MessageDigest.getInstance("MD5");
//			
//			 final byte[] passwordDigest = md.digest(key.getBytes("utf-8")); 
        	
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            final SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            final String decryptedString = new String(cipher.doFinal(base64DecodeBytes(strToDecrypt)));
            return decryptedString;
        }
        catch (Exception e)
        {
          e.printStackTrace();

        }
        return null;
    }
    
    public static String padRight(String s, int n) {
        while (s.length() < n)
        {
            s+="\0";
        }
        return s;
    }

}
