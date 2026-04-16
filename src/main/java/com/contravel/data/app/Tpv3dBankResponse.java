package com.contravel.data.app;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Tpv3dBankResponse {

	private String merchantId;
	private String merchantName;
	private String xid;
	private String eci;
	private String cavv;
	private String status;
	private String reference;
	private String cardType;
	private String total;
}
