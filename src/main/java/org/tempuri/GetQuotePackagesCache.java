/**
 * GetQuotePackagesCache.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuotePackagesCache  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String ip;

    private java.lang.String c;

    private java.lang.String l;

    private java.lang.String qi;

    private java.lang.String rk;

    public GetQuotePackagesCache() {
    }

    public GetQuotePackagesCache(
           java.lang.String a,
           java.lang.String ip,
           java.lang.String c,
           java.lang.String l,
           java.lang.String qi,
           java.lang.String rk) {
           this.a = a;
           this.ip = ip;
           this.c = c;
           this.l = l;
           this.qi = qi;
           this.rk = rk;
    }


    /**
     * Gets the a value for this GetQuotePackagesCache.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this GetQuotePackagesCache.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the ip value for this GetQuotePackagesCache.
     * 
     * @return ip
     */
    public java.lang.String getIp() {
        return ip;
    }


    /**
     * Sets the ip value for this GetQuotePackagesCache.
     * 
     * @param ip
     */
    public void setIp(java.lang.String ip) {
        this.ip = ip;
    }


    /**
     * Gets the c value for this GetQuotePackagesCache.
     * 
     * @return c
     */
    public java.lang.String getC() {
        return c;
    }


    /**
     * Sets the c value for this GetQuotePackagesCache.
     * 
     * @param c
     */
    public void setC(java.lang.String c) {
        this.c = c;
    }


    /**
     * Gets the l value for this GetQuotePackagesCache.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this GetQuotePackagesCache.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the qi value for this GetQuotePackagesCache.
     * 
     * @return qi
     */
    public java.lang.String getQi() {
        return qi;
    }


    /**
     * Sets the qi value for this GetQuotePackagesCache.
     * 
     * @param qi
     */
    public void setQi(java.lang.String qi) {
        this.qi = qi;
    }


    /**
     * Gets the rk value for this GetQuotePackagesCache.
     * 
     * @return rk
     */
    public java.lang.String getRk() {
        return rk;
    }


    /**
     * Sets the rk value for this GetQuotePackagesCache.
     * 
     * @param rk
     */
    public void setRk(java.lang.String rk) {
        this.rk = rk;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuotePackagesCache)) return false;
        GetQuotePackagesCache other = (GetQuotePackagesCache) obj;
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
            ((this.ip==null && other.getIp()==null) || 
             (this.ip!=null &&
              this.ip.equals(other.getIp()))) &&
            ((this.c==null && other.getC()==null) || 
             (this.c!=null &&
              this.c.equals(other.getC()))) &&
            ((this.l==null && other.getL()==null) || 
             (this.l!=null &&
              this.l.equals(other.getL()))) &&
            ((this.qi==null && other.getQi()==null) || 
             (this.qi!=null &&
              this.qi.equals(other.getQi()))) &&
            ((this.rk==null && other.getRk()==null) || 
             (this.rk!=null &&
              this.rk.equals(other.getRk())));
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
        if (getIp() != null) {
            _hashCode += getIp().hashCode();
        }
        if (getC() != null) {
            _hashCode += getC().hashCode();
        }
        if (getL() != null) {
            _hashCode += getL().hashCode();
        }
        if (getQi() != null) {
            _hashCode += getQi().hashCode();
        }
        if (getRk() != null) {
            _hashCode += getRk().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuotePackagesCache.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuotePackagesCache"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("a");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "a"));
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
        elemField.setFieldName("c");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "c"));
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
        elemField.setFieldName("qi");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "qi"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rk");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "rk"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
