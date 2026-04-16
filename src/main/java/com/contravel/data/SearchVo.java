package com.contravel.data;

import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.contravel.data.app.InputRoom;
import com.contravel.lang.DestinoTypeEnum;
import com.contravel.utils.BasicFunctions;

public class SearchVo implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idHotel = "";
	private Date checkIn = null;
	private Date checkOut = null;
	private Date bookIni;
	private Date bookFin;
	private Integer numCuartos = 1;
	private String category = "";
	private String paisSelect;
	private String destino;
	private String destinoName;
	private DestinoTypeEnum destinoTipo;
	private Integer numNomches;
	private String ipLocal;
	private String ipCliente;
	private double latitude;
	private double longitude;
	private String nationality;
	
	private List<CuartoVo> cuartos;
	
	private List<InputRoom> cuartosList;
	
	private String sessionTor;
	
	private List<String> searchFiles;
	
	public SearchVo(){
		
	}
	
	public SearchVo(SearchVo search){
		idHotel = search.getIdHotel();
		destino = search.getDestino();
		checkIn = search.getCheckIn();
		checkOut = search.getCheckOut();
		category = search.getCategory();
		paisSelect = search.getPaisSelect();
		destino = search.getDestino();
		destinoName = search.getDestinoName();
		numNomches = search.getNumNomches();
		ipLocal = search.getIpLocal();
		numCuartos = search.getNumCuartos();
		ipCliente = search.getIpCliente();
		if(search.getCuartos() != null){
			List<CuartoVo> cuartosList = new ArrayList<CuartoVo>();
			for(CuartoVo cuarto: search.getCuartos()){
				CuartoVo cuartoVo = new CuartoVo();
				cuartoVo.setAdultos(cuarto.getAdultos());
				cuartoVo.setChild(cuarto.getChild());
				cuartoVo.setNumCuartos(cuarto.getNumCuartos());
				if(cuartoVo.getChild() > 0){
					Integer[] edadesCopia = new Integer[cuarto.getListaEdades().length];
					System.arraycopy(cuarto.getListaEdades(), 0, edadesCopia, 0, cuarto.getListaEdades().length);
					
//					for(int j = 0 ; j < cuarto.getListaEdades().length; j++){
//						Integer
//					}
//					Integer[] obj = (Integer[]) edades.toArray();
					cuartoVo.setListaEdades(edadesCopia);
				}
				cuartosList.add(cuartoVo);
			}
			cuartos = cuartosList;
		}
		//liga la lista de archivos
		searchFiles = search.getSearchFiles();
		
		//cuartos = search.getCuartos();
		sessionTor = search.getSessionTor();
		destinoTipo = search.getDestinoTipo();
		latitude = search.getLatitude();
		latitude = search.getLongitude();
		nationality = search.getNationality();
	}
	
	public SearchVo(SearchRequest search){
		destino = search.getDestino();
		checkIn = search.getCheckIn();
		checkOut = search.getCheckOut();
		numCuartos = search.getNumCuartos();
		ipCliente = search.getIpCliente();
		cuartos = search.getCuartos();
		destinoTipo = DestinoTypeEnum.toEnum(search.getTipoDestino());
		nationality = search.getNationality();
	}

	public String getIdHotel() {
		return idHotel;
	}
	public void setIdHotel(String idHotel) {
		this.idHotel = idHotel;
	}
	public Date getCheckIn() {
		return checkIn;
	}
	public void setCheckIn(Date checkIn) {
		this.checkIn = checkIn;
	}
	public Date getCheckOut() {
		return checkOut;
	}
	public void setCheckOut(Date checkOut) {
		this.checkOut = checkOut;
	}
	public String getFechaEntrada(){
		try {
			return BasicFunctions.dateToString(checkIn, "dd-MMM-yyyy");
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getFechaSalida(){
		try {
			return BasicFunctions.dateToString(checkOut, "dd-MMM-yyyy");
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return "";
	}
	public String getBookIniStr(){
		try {
			if(bookIni!=null){
				Date currentDate = new Date(System.currentTimeMillis());
				if(bookIni.after(currentDate)){
					return BasicFunctions.dateToString(bookIni, "dd-MMM-yyyy");
				}else{
					return BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd-MMM-yyyy");
				}
				
			}else{
				return BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd-MMM-yyyy");
				
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void setBookIniStr(String dato){
		
	}
	
	public void setBookFinStr(String dato){
		
	}
	
	public String getBookFinStr(){
		try {
			if(bookFin!=null){
				return BasicFunctions.dateToString(bookFin, "dd-MMM-yyyy");
			}
			
			if(bookFin!=null){
				Date currentDate = new Date(System.currentTimeMillis());
				if(!bookFin.after(currentDate)){
					return BasicFunctions.dateToString(bookFin, "dd-MMM-yyyy");
				}
				
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return null;
	}
	public Integer getNumCuartos() {
		return numCuartos;
	}
	public void setNumCuartos(Integer numCuartos) {
		this.numCuartos = numCuartos;
	}
	public List<CuartoVo> getCuartos() {
		return cuartos;
	}
	public void setCuartos(List<CuartoVo> cuartos) {
		this.cuartos = cuartos;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getPaisSelect() {
		return paisSelect;
	}
	public void setPaisSelect(String paisSelect) {
		this.paisSelect = paisSelect;
	}
	public String getDestino() {
		return destino;
	}
	public void setDestino(String destino) {
		this.destino = destino;
	}
	public Integer getNumNomches() {
		
		if(checkIn != null && checkOut != null){
			return BasicFunctions.daysBetweenDatesRound(checkIn, checkOut);
		}
		return numNomches;
	}
	public void setNumNomches(Integer numNomches) {
		this.numNomches = numNomches;
	}
	public String getIpLocal() {
		return ipLocal;
	}
	public void setIpLocal(String ipLocal) {
		this.ipLocal = ipLocal;
	}
	public String getIpCliente() {
		return ipCliente;
	}
	public void setIpCliente(String ipCliente) {
		this.ipCliente = ipCliente;
	}

	public DestinoTypeEnum getDestinoTipo() {
		return destinoTipo;
	}

	public void setDetinoTipo(DestinoTypeEnum destinoTipo) {
		this.destinoTipo = destinoTipo;
	}

	public String getDestinoName() {
		return destinoName;
	}

	public void setDestinoName(String destinoName) {
		this.destinoName = destinoName;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	public List<InputRoom> getCuartosList() {
		return cuartosList;
	}

	public void setCuartosList(List<InputRoom> cuartosList) {
		this.cuartosList = cuartosList;
	}

	public Date getBookIni() {
		return bookIni;
	}

	public void setBookIni(Date bookIni) {
		this.bookIni = bookIni;
	}

	public Date getBookFin() {
		return bookFin;
	}

	public void setBookFin(Date bookFin) {
		this.bookFin = bookFin;
	}

	public String getSessionTor() {
		return sessionTor;
	}

	public void setSessionTor(String sessionTor) {
		this.sessionTor = sessionTor;
	}

	public List<String> getSearchFiles() {
		if(searchFiles == null){
			searchFiles = new ArrayList<String>();
		}
		return searchFiles;
	}

	public void setSearchFiles(List<String> searchFiles) {
		this.searchFiles = searchFiles;
	}

	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	@Override
	public String toString() {
		return "SearchVo [idHotel=" + idHotel + ", checkIn=" + checkIn + ", checkOut=" + checkOut + ", bookIni="
				+ bookIni + ", bookFin=" + bookFin + ", numCuartos=" + numCuartos + ", category=" + category
				+ ", paisSelect=" + paisSelect + ", destino=" + destino + ", destinoName=" + destinoName
				+ ", destinoTipo=" + destinoTipo + ", numNomches=" + numNomches + ", ipLocal=" + ipLocal
				+ ", ipCliente=" + ipCliente + ", latitude=" + latitude + ", longitude=" + longitude + ", nationality="
				+ nationality + ", cuartos=" + cuartos + ", cuartosList=" + cuartosList + ", sessionTor=" + sessionTor
				+ ", searchFiles=" + searchFiles + "]";
	}
	
	
	
}
