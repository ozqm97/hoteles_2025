package com.contravel.data.safekey.RetrievePayer;

public class _3DSecureV2 {
	private String ServerTransactionId;
	private String acsTransactionId;
	private String directoryServerId;
	private String dsTransactionId;
	private Boolean methodCompleted;
	private String methodSupported;
	private String protocolVersion;
	private String requestorId;
	private String requestorName;
	private String transactionStatus;
	
	
	public String getServerTransactionId() {
		return ServerTransactionId;
	}
	public void setServerTransactionId(String serverTransactionId) {
		ServerTransactionId = serverTransactionId;
	}
	public String getAcsTransactionId() {
		return acsTransactionId;
	}
	public void setAcsTransactionId(String acsTransactionId) {
		this.acsTransactionId = acsTransactionId;
	}
	public String getDirectoryServerId() {
		return directoryServerId;
	}
	public void setDirectoryServerId(String directoryServerId) {
		this.directoryServerId = directoryServerId;
	}
	public String getDsTransactionId() {
		return dsTransactionId;
	}
	public void setDsTransactionId(String dsTransactionId) {
		this.dsTransactionId = dsTransactionId;
	}
	public Boolean getMethodCompleted() {
		return methodCompleted;
	}
	public void setMethodCompleted(Boolean methodCompleted) {
		this.methodCompleted = methodCompleted;
	}
	public String getMethodSupported() {
		return methodSupported;
	}
	public void setMethodSupported(String methodSupported) {
		this.methodSupported = methodSupported;
	}
	public String getProtocolVersion() {
		return protocolVersion;
	}
	public void setProtocolVersion(String protocolVersion) {
		this.protocolVersion = protocolVersion;
	}
	public String getRequestorId() {
		return requestorId;
	}
	public void setRequestorId(String requestorId) {
		this.requestorId = requestorId;
	}
	public String getRequestorName() {
		return requestorName;
	}
	public void setRequestorName(String requestorName) {
		this.requestorName = requestorName;
	}
	public String getTransactionStatus() {
		return transactionStatus;
	}
	public void setTransactionStatus(String transactionStatus) {
		this.transactionStatus = transactionStatus;
	}
	@Override
	public String toString() {
		return "_3DSecureV2 [acsTransactionId=" + acsTransactionId + ", directoryServerId=" + directoryServerId
				+ ", dsTransactionId=" + dsTransactionId + ", methodCompleted=" + methodCompleted + ", methodSupported="
				+ methodSupported + ", protocolVersion=" + protocolVersion + ", requestorId=" + requestorId
				+ ", requestorName=" + requestorName + ", transactionStatus=" + transactionStatus + "]";
	}
	
	
	
}
