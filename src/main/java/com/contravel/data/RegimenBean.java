package com.contravel.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.utils.BasicFunctions;

public class RegimenBean implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RegimenBean.class);
	
	private Double precioNeto = 0d;
	private Double precioPublico;
	private Double precioNetoAgencia;
	private Double precioSinPromo;
	private String descPromo;
	private String promoId;
	private String descPlanComida;
	private String included;
	private String codeAdults;
	private String descAdultos;
	private PlanComidaEnum diasAdultos;
	private String codeChildren;
	private String descChildren;
	private PlanComidaEnum diasChildren;
	private String codeReg="";
	//para hotelbeds
	private String rateCommentsId = "";
	private String rateCommentsStr = "";
	private String moneda;
	private boolean reembolsable = true;
	private List<String> codigoRegimenLin;
	private String cancelationDesc;
	private int cancelationDays;
	private Date fechaLimitePago;
	
	private Double oldPrecioPublic;
	private Double oldPrecioNeto;
	private boolean changeRate;
	
	private RoomStateEnum statusRegimen;
	
	
	//Datos de hoteldo
	private String rateKey = "";
	private String marketId="";
	private int contract = 0 ;
	
	/*
	 * public String toString(){
	 * 
	 * StringBuffer buf = new StringBuffer();
	 * 
	 * buf.append(codeReg); buf.append(" "+included); buf.append(" "+precioNeto);
	 * buf.append(" "+descPlanComida); buf.append(" "+precioPublico);
	 * 
	 * return buf.toString(); }
	 */
	
	
	
	public Double getPrecioNeto() {
		return precioNeto;
	}
	@Override
	public String toString() {
		return "RegimenBean [precioNeto=" + precioNeto + ", precioPublico=" + precioPublico + ", precioNetoAgencia="
				+ precioNetoAgencia + ", precioSinPromo=" + precioSinPromo + ", descPromo=" + descPromo + ", promoId="
				+ promoId + ", descPlanComida=" + descPlanComida + ", included=" + included + ", codeAdults="
				+ codeAdults + ", descAdultos=" + descAdultos + ", diasAdultos=" + diasAdultos + ", codeChildren="
				+ codeChildren + ", descChildren=" + descChildren + ", diasChildren=" + diasChildren + ", codeReg="
				+ codeReg + ", rateCommentsId=" + rateCommentsId + ", rateCommentsStr=" + rateCommentsStr + ", moneda="
				+ moneda + ", reembolsable=" + reembolsable + ", codigoRegimenLin=" + codigoRegimenLin
				+ ", cancelationDesc=" + cancelationDesc + ", cancelationDays=" + cancelationDays + ", fechaLimitePago="
				+ fechaLimitePago + ", oldPrecioPublic=" + oldPrecioPublic + ", oldPrecioNeto=" + oldPrecioNeto
				+ ", changeRate=" + changeRate + ", statusRegimen=" + statusRegimen + ", rateKey=" + rateKey
				+ ", marketId=" + marketId + ", contract=" + contract + "]";
	}
	public void setPrecioNeto(Double precio) {
		this.precioNeto = precio;
	}
	public Double getPrecioPublico() {
		return precioPublico;
	}
	
	public String getPrecioPublicoStr() {
		if(precioPublico!=null){
			 return String.format("%.2f", precioPublico);
		}
		return "";
	}
	
	public void setPrecioPublico(Double precioPublico) {
		
//		if(precio != null){
//			Double comision = BasicFunctions.getDecimal(2, (((precio / precioPublico)-1)*(-100)));
//			
//			if(comision >= 30){
//				this.precioPublico = precio*100/(100-28);
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else if(comision >= 25){
//				this.precioPublico = precio*100/(100-24);
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else if(comision >= 21){
//				this.precioPublico = precio*100/(100-20);
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else if(comision > 16){
//				
//				if(comision%Math.floor(comision) > 0 ){
//					logger.debug("comision:"+comision+" nueva:"+Math.floor(comision)+"  precio:"+precioPublico+ " nuevo:"+(precio*100/(100-Math.floor(comision))));
//					this.precioPublico = precio*100/(100-Math.floor(comision));
//				}else{
//					this.precioPublico = precioPublico;
//				}
//				
//			}else{
//				this.precioPublico = precioPublico;
//			}
//			
//			// pruebas menor precio
//			
////			if(comision > 1){
////				this.precioPublico = precioNeto*100/(100-1);
////				//System.out.println("Actualiza precio publico:"+descPlanComida);
////			}else{
////				this.precioPublico = precioPublico;
////			}
//			
//		}else{
//		
//			this.precioPublico = precioPublico;
//		}
		
//		if(precioNeto != null){
//			Double comision = BasicFunctions.getDecimal(2, (((precioNeto / precioPublico)-1)*(-100)));
//			//Double comisionContravel = VariablesApp.getComsionContravel();
//			Double residuo = comision % Math.floor(comision);
//			//System.out.println("comision:"+comision);
//			
//			if(comision >= 42){
//				this.precioPublico = precioNeto*100/(100-34);
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else if(comision >= 35){
//				this.precioPublico = precioNeto*100/(100-30);
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else if(comision >= 30){
//				this.precioPublico = precioNeto*100/(100-26);
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else if(comision >= 19.98){
//				if(residuo > 0.98){
//					this.precioPublico = BasicFunctions.getDecimal(2, precioNeto*100/(100-Math.round(comision)));
//				}else{
//					this.precioPublico = BasicFunctions.getDecimal(2, precioNeto*100/(100-Math.floor(comision)));
//				}
//				//System.out.println("Actualiza precio publico:"+descPlanComida);
//			}else{
//				//this.precioPublico = precioPublico;
			
				this.precioPublico = BasicFunctions.getDecimal(2,precioPublico);
//			}
//			
//		}
		
		
	}
	public String getDescPlanComida() {
		return descPlanComida;
	}
	public void setDescPlanComida(String descPlanComida) {
		this.descPlanComida = descPlanComida;
	}
	public String getCodeChildren() {
		return codeChildren;
	}
	public void setCodeChildren(String codeChildren) {
		this.codeChildren = codeChildren;
	}
	public String getDescChildren() {
		return descChildren;
	}
	public void setDescChildren(String descChildren) {
		this.descChildren = descChildren;
	}
	public String getIncluded() {
		return included;
	}
	public void setIncluded(String included) {
		this.included = included;
	}
	public String getCodeAdults() {
		return codeAdults;
	}
	public void setCodeAdults(String codeAdults) {
		this.codeAdults = codeAdults;
	}
	public String getDescAdultos() {
		return descAdultos;
	}
	public void setDescAdultos(String descAdultos) {
		this.descAdultos = descAdultos;
	}
	public PlanComidaEnum getDiasAdultos() {
		return diasAdultos;
	}
	public void setDiasAdultos(PlanComidaEnum diasAdultos) {
		this.diasAdultos = diasAdultos;
	}
	public PlanComidaEnum getDiasChildren() {
		return diasChildren;
	}
	public void setDiasChildren(PlanComidaEnum diasChildren) {
		this.diasChildren = diasChildren;
	}
	public String getPromoId() {
		return promoId;
	}
	public void setPromoId(String promoId) {
		this.promoId = promoId;
	}
	public String getCodeReg() {
		return codeReg;
	}
	public void setCodeReg(String codeReg) {
		this.codeReg = codeReg;
	}

	public String getMoneda() {
		return moneda;
	}

	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}

	public boolean isReembolsable() {
		return reembolsable;
	}

	public void setReembolsable(boolean reembolsable) {
		this.reembolsable = reembolsable;
	}
	
	public String getReembolsableStr() {
		if(reembolsable){
			return "";
		}else{
			return "No Reembolsable";
		}
	} 

	public List<String> getCodigoRegimenLin() {
		if(this.codigoRegimenLin == null){
			this.codigoRegimenLin = new ArrayList<String>();
		}
		return codigoRegimenLin;
	}

	public void setCodigoRegimenLin(List<String> codeLin) {
		this.codigoRegimenLin = codeLin;
	}

	public Double getPrecioSinPromo() {
		return precioSinPromo;
	}

	public void setPrecioSinPromo(Double precioSinPromo) {
		this.precioSinPromo = precioSinPromo;
	}

	public String getDescPromo() {
		return descPromo;
	}

	public void setDescPromo(String descPromo) {
		this.descPromo = descPromo;
	}

	public String getCancelationDesc() {
		return cancelationDesc;
	}

	public void setCancelationDesc(String cancelationDesc) {
		this.cancelationDesc = cancelationDesc;
	}
	
	//precio en formato de dos decimales
	public String getOldPrecioPublicStr() {
		if(oldPrecioPublic!=null){
			 return String.format("%.2f", oldPrecioPublic);
		}
		return "";
	}

	public Double getOldPrecioPublic() {
		return oldPrecioPublic;
	}

	public void setOldPrecioPublic(Double oldPrecioPublic) {
		this.oldPrecioPublic = oldPrecioPublic;
	}

	public Double getOldPrecioNeto() {
		return oldPrecioNeto;
	}

	public void setOldPrecioNeto(Double oldPrecioNeto) {
		this.oldPrecioNeto = oldPrecioNeto;
	}

	public boolean isChangeRate() {
		return changeRate;
	}

	public void setChangeRate(boolean changeRate) {
		this.changeRate = changeRate;
	}

	public int getCancelationDays() {
		return cancelationDays;
	}

	public void setCancelationDays(int cancelationDays) {
		this.cancelationDays = cancelationDays;
	}

	public String getRateCommentsId() {
		return rateCommentsId;
	}

	public void setRateCommentsId(String rateCommentsId) {
		this.rateCommentsId = rateCommentsId;
	}

	public String getRateCommentsStr() {
		return rateCommentsStr;
	}

	public void setRateCommentsStr(String rateCommentsStr) {
		this.rateCommentsStr = rateCommentsStr;
	}

	public RoomStateEnum getStatusRegimen() {
		return statusRegimen;
	}

	public void setStatusRegimen(RoomStateEnum statusRegimen) {
		this.statusRegimen = statusRegimen;
	}

	public Date getFechaLimitePago() {
		return fechaLimitePago;
	}

	public void setFechaLimitePago(Date fechaLimitePago) {
		this.fechaLimitePago = fechaLimitePago;
	}

	public Double getPrecioNetoAgencia() {
		return precioNetoAgencia;
	}

	public void setPrecioNetoAgencia(Double precioAgencia) {
		this.precioNetoAgencia = BasicFunctions.getDecimal(2,precioAgencia);
	}

	
	
	public String getRateKey() {
		return rateKey;
	}

	public void setRateKey(String rateKey) {
		this.rateKey = rateKey;
	}

	public String getMarketId() {
		return marketId;
	}

	public void setMarketId(String marketId) {
		this.marketId = marketId;
	}

	public int getContract() {
		return contract;
	}

	public void setContract(int contract) {
		this.contract = contract;
	}
}
