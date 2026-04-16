/**
 * GetTaxDocuments.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetTaxDocuments  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String l;

    private java.lang.String ip;

    private boolean nal;

    public GetTaxDocuments() {
    }

    public GetTaxDocuments(
           java.lang.String a,
           java.lang.String l,
           java.lang.String ip,
           boolean nal) {
           this.a = a;
           this.l = l;
           this.ip = ip;
           this.nal = nal;
    }


    /**
     * Gets the a value for this GetTaxDocuments.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this GetTaxDocuments.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the l value for this GetTaxDocuments.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this GetTaxDocuments.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the ip value for this GetTaxDocuments.
     * 
     * @return ip
     */
    public java.lang.String getIp() {
        return ip;
    }


    /**
     * Sets the ip value for this GetTaxDocuments.
     * 
     * @param ip
     */
    public void setIp(java.lang.String ip) {
        this.ip = ip;
    }


    /**
     * Gets the nal value for this GetTaxDocuments.
     * 
     * @return nal
     */
    public boolean isNal() {
        return nal;
    }


    /**
     * Sets the nal value for this GetTaxDocuments.
     * 
     * @param nal
     */
    public void setNal(boolean nal) {
        this.nal = nal;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetTaxDocuments)) return false;
        GetTaxDocuments other = (GetTaxDocuments) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.a==null && other.getA()==null) || 
             (this.a!=null &&
              this.a.equals(other.getA()))) &&
            ((this.l==null && other.getL()==null) || 
             (this.l!=null &&
              this.l.equals(other.getL()))) &&
            ((this.ip==null && other.getIp()==null) || 
             (this.ip!=null &&
              this.ip.equals(other.getIp()))) &&
            this.nal == other.isNal();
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
        if (getA() != null) {
            _hashCode += getA().hashCode();
        }
        if (getL() != null) {
            _hashCode += getL().hashCode();
        }
        if (getIp() != null) {
            _hashCode += getIp().hashCode();
        }
        _hashCode += (isNal() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetTaxDocuments.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetTaxDocuments"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("a");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "a"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("l");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "l"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ip");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ip"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "nal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
