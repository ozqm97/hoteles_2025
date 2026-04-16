/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.utils;

import java.io.*;
import java.net.*;
import java.security.cert.Certificate;
import java.util.*;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

import org.apache.log4j.Logger;
import org.jdom.*;
import org.jdom.input.*;

import sun.net.www.protocol.https.HttpsURLConnectionImpl;

import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;


/**
 *
 * @author Gaby
 * http://www.transhotel-dev.com:1184/interfaces/jsp/XMLCallRequest.jsp
 */
public class CallXMLs
{

	public static final Logger logger = Logger.getLogger(CallXMLs.class);
	
	public static boolean useHttps;
	
   /**
     * Funcion soporta envio de mensajes https
     */
    public static String[] DoPost(String pXML, String pCall, boolean secureProtocol) throws
            MalformedURLException, IOException, ProtocolException
    {
        String XMLParams;
        URL servletURL;
        HttpURLConnection httpcon;
        HttpsURLConnectionImpl httspcon;
        OutputStream sout;
        Writer wout;
        String[] XMLResponse;
        XMLParams = "pXML=" + pXML + "&pCall=" + pCall;

        if(secureProtocol && useHttps){
        	servletURL = new URL(VariablesApp.m_secureServletURL);
        }else{
        	servletURL = new URL(VariablesApp.m_servletURL);
        }

        if(useHttps && secureProtocol){
        	httspcon = (HttpsURLConnectionImpl) servletURL.openConnection();

        	httspcon.setHostnameVerifier(new HostnameVerifier() {
        	    public boolean verify(String hostname, SSLSession session)  {  
        		return true;
        	    }
        	});
        	//httspcon.connect();
        	httspcon.setDoOutput(true);
        	httspcon.setDoInput(true);
        	httspcon.setRequestMethod("POST");
            //SOP System.out.println("GOP: " + XMLParams);
            //SOP System.out.println("GOP:" + URLEncoder.encode(XMLParams, "ISO-8859-1"));
        	//print_https_cert(httspcon);
        	//httspcon.setDoOutput(true);
            sout = httspcon.getOutputStream();
            wout = new OutputStreamWriter(sout);
            //wout.write(URLEncoder.encode(XMLParams, "ISO-8859-1"));
            //wout.write(URLEncoder.encode(XMLParams, "UTF-8"));
            wout.write(XMLParams); // usando el tunel univac
            wout.flush();
            wout.close();
            XMLResponse = GetResponse(httspcon.getInputStream());
            //SOP System.out.println(XMLResponse.toString());
            httspcon.disconnect();
        }else{
        	httpcon = (HttpURLConnection) servletURL.openConnection();
        	 httpcon.setDoOutput(true);
             httpcon.setDoInput(true);
             httpcon.setRequestMethod("POST");
             //SOP System.out.println("GOP: " + XMLParams);
             //SOP System.out.println("GOP:" + URLEncoder.encode(XMLParams, "ISO-8859-1"));
             sout = httpcon.getOutputStream();
             wout = new OutputStreamWriter(sout);
             //wout.write(URLEncoder.encode(XMLParams, "ISO-8859-1"));
             wout.write(URLEncoder.encode(XMLParams, "UTF-8"));
             //wout.write(XMLParams); // usando el tunel univac
             wout.flush();
             wout.close();
             
             InputStream ie = httpcon.getInputStream();
             XMLResponse = GetResponse(ie);
             //SOP System.out.println(XMLResponse.toString());
             httpcon.disconnect();
        }
        
        return XMLResponse;
    }

    /**
     * GOP funcion proporcionada por transhotel que regresa el contenido de la respuesta de Transhotel
     * @param ie
     * @return la respuesta del webservice en Strings
     * @throws IOException
     */
    public static String[] GetResponse(InputStream ie) throws IOException
    {
        StringBuffer sb = new StringBuffer();
        String[] result = new String[2];
        int i = -1;

        Reader in = new InputStreamReader(ie, "UTF8");

        char[] buffer = new char[4096];
        int numchars = 0;
        String saux = "";

        while ((numchars = in.read(buffer)) != -1) {
            sb.append(buffer, 0, numchars);
        }
        
        saux = sb.toString();
        result[0] = saux;
        if ((i = saux.indexOf("<Message>")) != -1) {
            i = i + 9;
            result[1] = saux.substring(i, saux.indexOf("</Message>"));
        } else {
            result[1] = "-1";
        }
        //SOP System.out.println(result[0]);
        return result;
    }

    /**
     * GOP agrega al archivo nomArchivo el contenido de xml
     * @param xml normalmente la respuesta del xml de transhotel
     * @param nomArchivo
     */
    public void archivoXML1(String xml, String nomArchivo)
    {
        try {
            //GOP crea el archivo
        	logger.debug("Creando archivo>"+nomArchivo);
            Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(VariablesApp.rutaXML + nomArchivo), "UTF8"));

            //GOP escribe el contenido en el archivo
            out.write(xml);

            //GOP cierra el archivo
            out.close();
        } catch (java.io.IOException ioex) {
            //SOP
            System.out.println("No se pudo crear el archivo1, el error: " + ioex.toString());
            logger.debug("No se pudo crear el archivo archivo1, el error: " + ioex.toString());
        }
    }
    
    /**
     * GOP se hace un copia del archivo nombreArchivo a nomArchivo1
     * GOP normalmente para crear los archivo de posteriores
     * @param nomArchivo
     * @param nomArchivo1
     */
    public void archivoXML2(String nomArchivo, String nomArchivo1)
    {
        try {
            //GOP trae los archivos
            File inFile = new File(VariablesApp.rutaXML + nomArchivo);
            File outFile = new File(VariablesApp.rutaXML + nomArchivo1);

            //GOP abre los archivos
            FileInputStream in = new FileInputStream(inFile);
            FileOutputStream out = new FileOutputStream(outFile);

            //GOP recorre el archivo y lo va escribiendo
            int c;
            while ((c = in.read()) != -1) {
                out.write(c);
            }

            //GOP cierra los archivos
            in.close();
            out.close();

        } catch (java.io.IOException ioex) {
            //SOP
            System.out.println("No se pudo crear el archivo copia para posterior, el error: " + ioex.toString());
        }
    }

    /**
     * GOP Crea archivo del bono y lo almacena
     * @param bono trae el contenido del bono
     * @param nomArchivo nombre del archivo donde se va a guardar
     */
    public void archivoBono(String bono, String nomArchivo)
    {
        try {
            //GOP variables de archivos
            FileWriter fw = new FileWriter(nomArchivo);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter salida = new PrintWriter(bw);

            //GOP imprime el contenido del bono en la ruta y nombre del archivo
            salida.println(bono);

            //GOP cierra el archivo
            salida.close();
        } catch (java.io.IOException ioex) {
            //SOP
            System.out.println("No se pudo crear el archivo, el error: " + ioex.toString());
        }
    }

    /**
     * 
     * GOP Por lo que no se le asocia a ningun usuario
     * GOP Si el login es mas viejo de 30 min se vuelve a llamar si no se usa el mismo
     * GOP Se Utiliza para operaciones internas de los webservices, si el archivo
     * GOP es mas viejo creo el XML que manda llamar al login de transhotel
     * GOP despues leo el archivo y saco la sesion
     * @param usua
     * @return regresa la sesion activa del usuario de Transhotel
     * @throws MalformedURLException
     * @throws IOException
     */
    public String login(String usua) throws MalformedURLException, MalformedURLException, IOException
    {
        String[] result = new String[2];
        String pxml = "";
        String callName = "";
        String idSesion = "";
        Iterator i = null;
        Element raiz = null;
        Element sesion = null;
        Document doc = null;

        String nomArchivo = "archivoLogin" + usua + ".xml";

        //GOP Reviso si el archivo es mas viejo de los minutos establecidos
        if (fechaUpdate("MIN", nomArchivo)) {
            //GOP Es viejo
            //SOP System.out.println("entro en fecha update login");

            //GOP Llamo a la operacion "Login"
            callName = "Login";

            //GOP Creo el xml que voy a mandar a Transhotel, getEncabeza trae el formato estandar del inicio del xml
            String encabeza = "<?xml version=\"1.0\" encoding=\"utf-8\"?>"; //GOP tipo de encabezado de XMLs
            pxml = encabeza + "<" + callName + ">";
            pxml += "<Username>" + VariablesApp.usuaTrans + "</Username><Password>" + VariablesApp.passTrans + "</Password>";
            pxml += "<Language>SPA</Language>";
            pxml += "</" + callName + ">";

            
            //GOP Mando llamar al XML y recibo una respuesta
            result = DoPost(pxml, callName,true);

            //SOP System.out.println("Login result0" + result[0]);
            //SOP System.out.println("Login result1" + result[1]);

            //GOP creo la respuesta y la meto a un archivo
            archivoXML1(result[0], nomArchivo);
        }

        try {
            //GOP usar el parser Xerces y no queremos que valide el documento
            SAXBuilder builder = new SAXBuilder(false); 
            
            //SOP System.out.println("Login antes de doc");
            doc = builder.build(new File(VariablesApp.rutaXML + nomArchivo));

            //construyo el arbol en memoria desde el fichero que se lo pasare por parametro.
            raiz = doc.getRootElement(); //tomo el elemento raiz

            //GOP obtengo el IDSession de Transhotel
            sesion = raiz.getChild("IDSession");

            //SOP System.out.println("antes de sesion" + sesion);
            //GOP asigno el IDSesion de Transhotel
            idSesion = sesion.getText();
            //SOP System.out.println(idSesion);

        }catch (org.jdom.input.JDOMParseException e) {
			
    	}catch (Exception err) {
            err.printStackTrace();
        } 

        //GOP regreso el IDSesion de Transhotel
        return idSesion;
    }

    /**
     * Este login se ocupa por vendedor, puesto que cada busqueda que haga el usuario se le asocia a el
     * Aqui solo se obtiene el idSession no se llama de nuevo si la sesion ya expiro
     * Se debe revisar antes de llegar aqui, si el login es mas viejo de 30 min debe regresar a nueva busqueda
     * Lee el archivo de la Ultima busqueda del usuario y saca la sesion
     * @param usua
     * @return regresa la sesion activa del usuario de Transhotel
     * @throws MalformedURLException
     * @throws IOException
     */

    public String login1(String usua) throws MalformedURLException, MalformedURLException, IOException
    {
        String idSesion = "";
        Element raiz = null;
        Element sesion = null;
        Document doc = null;

        String nomArchivo = "archivoLogin" + usua + ".xml";
        //String nomArchivo = SearchAvailabilityXMLDao.FILE_RESPONSE_BUSQUEDA+ usua + ".xml";
        
        try {
            //GOP usar el parser Xerces y no queremos que valide el documento
            SAXBuilder builder = new SAXBuilder(false);

            //GOP Traigo el contenido del archivo
            doc = builder.build(VariablesApp.rutaXML + nomArchivo);

            //GOP construyo el arbol en memoria desde el fichero que se lo pasara por parametro.
            raiz = doc.getRootElement(); //cojo el elemento raiz

            //GOP obtengo el IDSession de Transhotel
            sesion = raiz.getChild("IDSession");

            //GOP asigno el IDSesion de Transhotel
            idSesion = sesion.getText();
            //SOP System.out.println(idSesion);

        } catch (Exception err) {
            err.printStackTrace();
        }
        //GOP regreso el IDSesion de Transhotel
        return idSesion;
    }
    

    /**
     * Compara tiempo de modificacion del archivo segun el criterio de tiempo
     * @param tiempo
     *      GOP MIN si es mas viejo de 5 minutos
     *      GOP DIA si es mas viejo de 15 dias
     * @param nomArchivo nombre del archivo a revisar
     * @return un booleano si debe actualizarse el archovp
     */
    public boolean fechaUpdate(String tiempo, String nomArchivo)
    {
        File f = new File(VariablesApp.rutaXML + nomArchivo);
        Date fechaFile = new Date(f.lastModified());
        Date fechaUpdateDate = new Date();
        Calendar fechaUpdate = Calendar.getInstance();

        if (!f.exists()) {
            return true;
        }
        if (tiempo.compareTo("MIN") == 0) {
            fechaUpdate.add(Calendar.MINUTE, -5);
        } else if (tiempo.compareTo("DIA") == 0) {
            fechaUpdate.add(Calendar.DATE, -25);
        }

        fechaUpdateDate.setTime(fechaUpdate.getTimeInMillis());

        //SOP System.out.println(nomArchivo + " fechafile " + fechaFile.toString());
        //SOP System.out.println(nomArchivo + " fechaUpdate " + fechaUpdateDate.toString());
        //SOP System.out.println(fechaUpdateDate.compareTo(fechaFile) + " compare resultado");
        //SOP System.out.println(fechaUpdateDate.after(fechaFile) + " after resultado");

        return fechaUpdateDate.after(fechaFile);
    }
    
}
