package com.contravel.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.utils.BasicFunctions;

public class FileHelperXML implements Serializable, Runnable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final Logger logger = Logger.getLogger(FileHelperXML.class);

	private String rutaXML = "";

	public FileHelperXML(String rutaXML) {
		this.rutaXML = rutaXML;
	}

	public boolean creaRutaPath(String ruta) {

		try {

			File folder = new File(ruta);
			if (!folder.isDirectory()) {
				return folder.mkdirs();
			} else {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub

	}
	
	public void archivoBedsListXML(String xml, String nomArchivo, boolean carpetaFecha) {

		try {
			String rutaFecha = rutaXML;
			if (carpetaFecha) {
				if (!creaRutaPath(rutaFecha)) {
					System.out.println("No se pudo crear la ruta:" + rutaFecha);
					rutaFecha = rutaXML;
				}
			}
			logger.debug("Creando archivo>" + nomArchivo);
			Writer out = new BufferedWriter(
					new OutputStreamWriter(new FileOutputStream(rutaFecha + nomArchivo), "UTF-8"));
			if (xml == null) {
				out.write("respuesta nula");
			} else {
				out.write(xml);
			}
			out.close();
		} catch (Exception ioex) {
			System.out.println("No se pudo crear el " + nomArchivo + ", el error: " + ioex.toString());
			logger.debug("No se pudo crear el archivo " + nomArchivo + ", el error: " + ioex.toString());
			logger.debug(xml);
		}

	}

	public void archivoXML1(String xml, String nomArchivo, boolean carpetaFecha) {

		try {
			String rutaFecha = rutaXML;
			if (carpetaFecha) {
				Calendar cal = Calendar.getInstance();
				cal.setTimeInMillis(System.currentTimeMillis());
				String fecha = BasicFunctions.dateToString(cal.getTime(), "yyyyMMM").toUpperCase();
				String semana = cal.get(Calendar.WEEK_OF_MONTH) + "";
				rutaFecha = rutaFecha + fecha + "/SEMANA" + semana + "/";
				if (!creaRutaPath(rutaFecha)) {
					rutaFecha = rutaXML;
				}
			}

			logger.debug("Creando archivo>" + nomArchivo);
			Writer out = new BufferedWriter(
					new OutputStreamWriter(new FileOutputStream(rutaFecha + nomArchivo), "UTF-8"));
			if (xml == null) {
				out.write("respuesta nula");
			} else {
				out.write(xml);
			}
			out.close();
		} catch (Exception ioex) {
			logger.debug("No se pudo crear el archivo " + nomArchivo + ", el error: " + ioex.toString());
			logger.debug(xml);
		}

	}

	public String getCurrentPathFilesXml() {
		try {
			Calendar cal = Calendar.getInstance();
			cal.setTimeInMillis(System.currentTimeMillis());
			String fecha = BasicFunctions.dateToString(cal.getTime(), "yyyyMMM").toUpperCase();
			String semana = cal.get(Calendar.WEEK_OF_MONTH) + "";
			return rutaXML + fecha + "/SEMANA" + semana + "/";
		} catch (Exception e) {
			logger.debug("Error al obtener ruta", e);
			return "";
		}
	}

	public void copyToFolder(String path, List<String> files) {

		try {

			String pathError = path + "ERRORS/";

			if (!creaRutaPath(pathError)) {
				System.out.println("No se pudo crear la ruta:" + pathError);
			}

			for (String file : files) {
				Files.copy(new File(path + file).toPath(), new File(pathError + file).toPath(),
						StandardCopyOption.REPLACE_EXISTING);
			}

		} catch (Exception e) {
			logger.debug("Error al obtener ruta", e);
		}

	}

	public List<String> readFileLines(String fileName) {
		List<String> sb = new ArrayList<String>();
		try {

			// FileReader input = new FileReader(rutaXML+fileName);
			InputStreamReader input = new InputStreamReader(new FileInputStream(rutaXML + fileName), "UTF-8");
			BufferedReader bufRead = new BufferedReader(input);
			String myLine = null;

			while ((myLine = bufRead.readLine()) != null) {
				sb.add(myLine);
			}

			bufRead.close();

		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.getCause(), e);
		}
		// SOP System.out.println(result[0]);
		return sb;
	}
}
