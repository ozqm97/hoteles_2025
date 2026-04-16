package com.contravel.globalizer.hotelbeds.hotels;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "")
public class AuditData {
	
    @XmlAttribute
    protected Integer processTime;
    @XmlAttribute
    protected String timestamp;
    @XmlAttribute
    protected String requestHost;
    @XmlAttribute
    protected String serverId;
    @XmlAttribute
    protected String environment;
    @XmlAttribute
    protected String release;
	public Integer getProcessTime() {
		return processTime;
	}
	public void setProcessTime(Integer processTime) {
		this.processTime = processTime;
	}
	public String getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}
	public String getRequestHost() {
		return requestHost;
	}
	public void setRequestHost(String requestHost) {
		this.requestHost = requestHost;
	}
	public String getServerId() {
		return serverId;
	}
	public void setServerId(String serverId) {
		this.serverId = serverId;
	}
	public String getEnvironment() {
		return environment;
	}
	public void setEnvironment(String environment) {
		this.environment = environment;
	}
	public String getRelease() {
		return release;
	}
	public void setRelease(String release) {
		this.release = release;
	}
	@Override
	public String toString() {
		return "AuditData [processTime=" + processTime + ", timestamp=" + timestamp + ", requestHost=" + requestHost
				+ ", serverId=" + serverId + ", environment=" + environment + ", release=" + release + "]";
	}
	
}
