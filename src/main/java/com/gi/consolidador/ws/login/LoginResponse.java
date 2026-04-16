/**
 * LoginResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.gi.consolidador.ws.login;

public class LoginResponse  implements java.io.Serializable {
    private java.lang.String uuid;

    private java.util.Calendar expirity;

    private com.gi.consolidador.ws.login.User user;

    private com.gi.consolidador.ws.login.Agency agency;

    public LoginResponse() {
    }

    public LoginResponse(
           java.lang.String uuid,
           java.util.Calendar expirity,
           com.gi.consolidador.ws.login.User user,
           com.gi.consolidador.ws.login.Agency agency) {
           this.uuid = uuid;
           this.expirity = expirity;
           this.user = user;
           this.agency = agency;
    }


    /**
     * Gets the uuid value for this LoginResponse.
     * 
     * @return uuid
     */
    public java.lang.String getUuid() {
        return uuid;
    }


    /**
     * Sets the uuid value for this LoginResponse.
     * 
     * @param uuid
     */
    public void setUuid(java.lang.String uuid) {
        this.uuid = uuid;
    }


    /**
     * Gets the expirity value for this LoginResponse.
     * 
     * @return expirity
     */
    public java.util.Calendar getExpirity() {
        return expirity;
    }


    /**
     * Sets the expirity value for this LoginResponse.
     * 
     * @param expirity
     */
    public void setExpirity(java.util.Calendar expirity) {
        this.expirity = expirity;
    }


    /**
     * Gets the user value for this LoginResponse.
     * 
     * @return user
     */
    public com.gi.consolidador.ws.login.User getUser() {
        return user;
    }


    /**
     * Sets the user value for this LoginResponse.
     * 
     * @param user
     */
    public void setUser(com.gi.consolidador.ws.login.User user) {
        this.user = user;
    }


    /**
     * Gets the agency value for this LoginResponse.
     * 
     * @return agency
     */
    public com.gi.consolidador.ws.login.Agency getAgency() {
        return agency;
    }


    /**
     * Sets the agency value for this LoginResponse.
     * 
     * @param agency
     */
    public void setAgency(com.gi.consolidador.ws.login.Agency agency) {
        this.agency = agency;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof LoginResponse)) return false;
        LoginResponse other = (LoginResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.uuid==null && other.getUuid()==null) || 
             (this.uuid!=null &&
              this.uuid.equals(other.getUuid()))) &&
            ((this.expirity==null && other.getExpirity()==null) || 
             (this.expirity!=null &&
              this.expirity.equals(other.getExpirity()))) &&
            ((this.user==null && other.getUser()==null) || 
             (this.user!=null &&
              this.user.equals(other.getUser()))) &&
            ((this.agency==null && other.getAgency()==null) || 
             (this.agency!=null &&
              this.agency.equals(other.getAgency())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getUuid() != null) {
            _hashCode += getUuid().hashCode();
        }
        if (getExpirity() != null) {
            _hashCode += getExpirity().hashCode();
        }
        if (getUser() != null) {
            _hashCode += getUser().hashCode();
        }
        if (getAgency() != null) {
            _hashCode += getAgency().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(LoginResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://login.ws.consolidador.gi.com", "LoginResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("uuid");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Uuid"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("expirity");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Expirity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("user");
        elemField.setXmlName(new javax.xml.namespace.QName("", "User"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://login.ws.consolidador.gi.com", "User"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agency");
        elemField.setXmlName(new javax.xml.namespace.QName("", "Agency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://login.ws.consolidador.gi.com", "Agency"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
