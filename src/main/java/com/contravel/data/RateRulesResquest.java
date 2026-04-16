package com.contravel.data;

import java.util.Date;
import java.util.List;

import com.contravel.data.SearchVo;

public class RateRulesResquest {
	private String ipcliente;
	private String destino;
	private String usuario;
	private Date checkIn;
	private Date checkOut;
	private String idHotel;
	private CuartoVo cuartos;
	private int contract;
	private String marketId;
	private String roomId;
	private String codeReg;
	private String rateRules;
	private int count;

	public String getIpcliente() {
		return ipcliente;
	}

	public void setIpcliente(String ipcliente) {
		this.ipcliente = ipcliente;
	}

	
	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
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

	public String getIdHotel() {
		return idHotel;
	}

	public void setIdHotel(String idHotel) {
		this.idHotel = idHotel;
	}

	public CuartoVo getCuartos() {
		return cuartos;
	}

	public void setCuartos(CuartoVo cuartos) {
		this.cuartos = cuartos;
	}

	public int getContract() {
		return contract;
	}

	public void setContract(int contract) {
		this.contract = contract;
	}

	public String getMarketId() {
		return marketId;
	}

	public void setMarketId(String marketId) {
		this.marketId = marketId;
	}

	public String getRoomId() {
		return roomId;
	}

	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

	public String getCodeReg() {
		return codeReg;
	}

	public void setCodeReg(String codeReg) {
		this.codeReg = codeReg;
	}

	public String getRateRules() {
		return rateRules;
	}

	public void setRateRules(String rateRules) {
		this.rateRules = rateRules;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	@Override
	public String toString() {
		return "RateRulesResquest [ipcliente=" + ipcliente + ", destino=" + destino + ", usuario=" + usuario
				+ ", checkIn=" + checkIn + ", checkOut=" + checkOut + ", idHotel=" + idHotel + ", cuartos=" + cuartos
				+ ", contract=" + contract + ", marketId=" + marketId + ", roomId=" + roomId + ", codeReg=" + codeReg
				+ ", rateRules=" + rateRules + "]";
	}


}
