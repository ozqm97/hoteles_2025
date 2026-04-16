package com.contravel.email;

import javax.mail.internet.*;
import javax.mail.*;

import java.io.File;
import java.util.*;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;

import org.apache.log4j.Logger;


public class EmailsDaoJdbc
{

	private static final Logger logger = Logger.getLogger( EmailsDaoJdbc.class );
	
//    String username = "hoteles@contravel.com.mx"; 	// specify your email id here (sender's email id)
//    String password = "hotcon12";	// specify your password here

//    private class SMTPAuthenticator extends javax.mail.Authenticator
//    {
//
//        @Override
//        public PasswordAuthentication getPasswordAuthentication()
//        {
//            return new PasswordAuthentication(username, password);
//        }
//    }
	
	private SMTPAuthenticator auth = null;
	
    public EmailsDaoJdbc() {
    	auth = SMTPAuthenticator.getInstance(SMTPAuthenticator.MAIL_HOTELES);
	}
	
    public static void main(String[] args) {
		EmailsDaoJdbc dao = new EmailsDaoJdbc();
	
		
		dao.enviarEmail("guillermo.martinez@contravel.com.mx", null, null, "test", "prueba", null);
		

	}
    
    

    public boolean enviarEmail(String to, String cc, String bcc, String subject, String text, String pathFile)
    {

        try {
            //to = "";
            //from = username;
            //subject = "probando";
            //text = "Text&oacute;";
            Properties props = System.getProperties();
            // -- Attaching to default Session, or we could start a new one --
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "mail.contravel.com.mx");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.port", "26");
            if(auth.isEnableTLS_12())props.put("mail.smtp.ssl.protocols", "TLSv1.2");

            //Authenticator auth = new SMTPAuthenticator();
            Session session = Session.getInstance(props, auth);
            // -- Create a new message --
            Message msg = new MimeMessage(session);
            // -- Set the FROM and TO fields --
            msg.setFrom(new InternetAddress(auth.getUsername()));
            if (to.contains("@")) {
                msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));
            }
            if (cc!=null && cc.contains("@")) {
                msg.setRecipients(Message.RecipientType.CC, InternetAddress.parse(cc, false));
            }
            if (bcc!=null && bcc.contains("@")) {
                msg.setRecipients(Message.RecipientType.BCC, InternetAddress.parse(bcc, false));
            }
            msg.setSubject(subject);

            // -- Set some other header information --
            //msg.setHeader("MyMail", "Mr. XYZ" );
            msg.setSentDate(new Date());

            if (pathFile != null && !pathFile.isEmpty()) {
                try {
                    
                	String[] pathFiles = pathFile.split(";");
                	
                	// Se crea el objeto Multipart y se le agrega el contenido
                    Multipart multipart = new MimeMultipart();
                	
                	BodyPart messageBodyPart = new MimeBodyPart();
                    messageBodyPart.setText(text);
                    multipart.addBodyPart(messageBodyPart);
                    
                	
                	for(int i = 0; i< pathFiles.length;i++){
                		
                		File f = new File(pathFiles[i]);
	                	
                		BodyPart messageAttach = new MimeBodyPart();
                		
	                    // Se adjunta el archivo
	                    DataSource source = new FileDataSource(pathFiles[i]);
	                    messageAttach.setDataHandler(new DataHandler(source));
	                    messageAttach.setFileName(f.getName());
	                    
	                    multipart.addBodyPart(messageAttach);
                	}
                    
                    
                    // Se incluye en el objeto Multipart y se envía
                    msg.setContent(multipart);
                } catch (Exception e) {
                	e.printStackTrace();
                    msg.setText("Favor de Comunicarse de inmediato a CONTRAVEL");
                }
            }else{
            	msg.setText(text);
            }

            // -- Send the message --
            Transport.send(msg);
            //SOP
            System.out.println("Message sent to " + to + " OK.");
            //SOP
            System.out.println("Message sent from " + auth.getUsername() + " OK.");
            //SOP
            System.out.println("Message sent cc " + cc + " OK.");
            //SOP
            System.out.println("Message sent bcc " + bcc + " OK.");
            
            logger.info("Message sent OK - to: " + to + " from: "+auth.getUsername() +" cc: "+cc+" bcc: "+bcc);
            return true;
        } catch (Exception ex) {
            //ex.printStackTrace();
            //SOP
            System.out.println("Exception " + ex);
            logger.error("Exception " + ex);
            return false;
        }

    }

    /**
     * img lista de imagenes:
     * "resources/teapot.jpg-cid"
     *
     * @return
     */
     public boolean sendHtmlMail(String toEmail, String cc, String bcc, String fromEmail, String subject, String textHtml, List<String> img, String pathFile, String fileName)
     {

         try {
             //to = "";
             //from = username;
             //subject = "probando";
             //text = "Text&oacute;";
             Properties properties = System.getProperties();
             // -- Attaching to default Session, or we could start a new one --
             properties.put("mail.transport.protocol", "smtp");
             properties.put("mail.smtp.starttls.enable", "true");
             properties.put("mail.smtp.host", "mail.contravel.com.mx");
             properties.put("mail.smtp.auth", "true");
             properties.put("mail.smtp.port", "26");
             if(auth.isEnableTLS_12())properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
             
             //Authenticator auth = new SMTPAuthenticator();
             Session session = Session.getInstance(properties, auth);
             // -- Create a new message --
             Message msg = new MimeMessage(session);
             
             MimeMultipart multipart = new MimeMultipart("related");
 			
             BodyPart messageBodyPart = new MimeBodyPart();
             messageBodyPart.setContent(textHtml, "text/html; charset=UTF-8");
             
             multipart.addBodyPart(messageBodyPart);
             
 			InternetAddress from = new InternetAddress(fromEmail); 
 			//InternetAddress to =new InternetAddress(toEmail); 
 			
 			if (toEmail.contains("@")) {
                 msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail, false));
             }if (bcc!=null && bcc.contains("@")) {
                 msg.setRecipients(Message.RecipientType.BCC, InternetAddress.parse(bcc, false));
             }
 			
 			msg.setFrom(from); 
 			//msg.addRecipient(Message.RecipientType.TO, to); 
 			msg.setSubject(subject); 
 			
 			msg.setSentDate(new Date());
// 			Multipart mp = new MimeMultipart("alternative"); 
// 			BodyPart bp1 = getFileBodyPart(text, "text/plain"); 
// 			mp.addBodyPart(bp1); 
 			//BodyPart bp2 = getFileBodyPart(pathFile, "text/html"); 
 			//mp.addBodyPart(bp2); 
 			
 			//msg.setContent("<html><head></head><body><h1>hola mundo</h1></body> </html>", "text/html");
 			
 			if(img!=null && !img.isEmpty()){
 				
 				for(int i = 0;i < img.size(); i++){
 					String resource = img.get(i).split("-")[0];
 					String cid = img.get(i).split("-")[1];
 					
 					MimeBodyPart imagePart = new MimeBodyPart();
 					
 					DataSource fds = new FileDataSource(resource);
 					//imagePart.attachFile("resources/teapot.jpg");
 					imagePart.setDataHandler(new DataHandler(fds));
 					
 					imagePart.attachFile(resource);
 		
 					imagePart.setContentID("<" + cid + ">");
 		
 					imagePart.setDisposition(MimeBodyPart.INLINE);
 		
 					
 					multipart.addBodyPart(imagePart);
 				}
 			}
 			
 			if (pathFile != null && !pathFile.isEmpty()) {
                
                try {
                	
                	File file = new File(pathFile);
                	if(file.exists()){
                    // Se adjunta el archivo
	                    messageBodyPart = new MimeBodyPart();
	                    DataSource source = new FileDataSource(pathFile);
	                    messageBodyPart.setDataHandler(new DataHandler(source));
	                    messageBodyPart.setFileName(fileName);
	                    multipart.addBodyPart(messageBodyPart);
                	}
                    // Se incluye en el objeto Multipart y se envía
                    //msg.setContent(multipart);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
 			
 			msg.setContent(multipart);
 			//msg.setContent(mp); 
 			
 			Transport.send(msg);
 			
 			System.out.println("Message sent to " + toEmail + " OK.");
 			
 			return true;
             	
         } catch (Exception ex) {
             //ex.printStackTrace();
             //SOP
             System.out.println("Exception " + ex);
             logger.error("Exception ", ex);
             return false;
         }

     }
     
     public SMTPAuthenticator getAuth() {
 		return auth;
 	}

 	public void setAuth(SMTPAuthenticator auth) {
 		this.auth = auth;
 	}
}

