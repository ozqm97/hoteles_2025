package com.contravel.service;

import com.contravel.utils.BasicFunctions;

public class RateService {
	
	
	public static Double addCommission(Double rate, Double commission){
		Double publicRate = rate / (100-commission) * 100;
		return BasicFunctions.getDecimal(2, publicRate);
	}
	
	public static Double publicRateAgency(Double netRate, Double commission){
		
//		Double publicRate = netRate / (100-commission) *100;
//		
//		return BasicFunctions.getDecimal(2, publicRate);
		
		Double publicRate = netRate + (netRate * (commission/100));
		return BasicFunctions.getDecimal(2, publicRate);
	}
	
	public static Double calculatePercentCommission(Double netRate, Double publicRate){
		
		Double comision = 100-(netRate*100/publicRate);
		return BasicFunctions.getDecimal(2, comision);
	}
	
	public static Double calculatePercentMarkup(Double netRate, Double publicRate){
		
		Double comision = 100*((publicRate/netRate)-1);
		return BasicFunctions.getDecimal(2, comision);
	}
	
	public static Double addBankCharge(Double rate, Double charge){
		if(charge > 0){
			Double montoCargo = rate*(charge/100);
			Double iva = montoCargo*0.16;
			
			return BasicFunctions.getDecimal(2, rate+montoCargo+iva);
		}else{
			return rate;
		}
	}
	
	public static Double removeBankCharge(Double rateFinal, Double charge){
		if(charge > 0){
			
			Double factorDivisor = (charge/100)+((charge/100)*0.16)+1;
			
			Double rateIni = rateFinal / factorDivisor;
			
			return BasicFunctions.getDecimal(2, rateIni);
		}else{
			return rateFinal;
		}
	}
	
}
