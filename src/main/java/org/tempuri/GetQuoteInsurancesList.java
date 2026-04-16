/**
 * GetQuoteInsurancesList.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteInsurancesList  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String ip;

    private java.lang.String c;

    private java.lang.String l;

    private java.lang.String ci;

    private java.lang.String sd;

    private java.lang.String at;

    private java.lang.String ki;

    public GetQuoteInsurancesList() {
    }

    public GetQuoteInsurancesList(
           java.lang.String a,
           java.lang.String ip,
           java.lang.String c,
           java.lang.String l,
           java.lang.String ci,
           java.lang.String sd,
           java.lang.String at,
           java.lang.String ki) {
           this.a = a;
           this.ip = ip;
           this.c = c;
           this.l = l;
           this.ci = ci;
           this.sd = sd;
           this.at = at;
           this.ki = ki;
    }


    /**
     * Gets the a value for this GetQuoteInsurancesList.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this GetQuoteInsurancesList.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the ip value for this GetQuoteInsurancesList.
     * 
     * @return ip
     */
    public java.lang.String getIp() {
        return ip;
    }


    /**
     * Sets the ip value for this GetQuoteInsurancesList.
     * 
     * @param ip
     */
    public void setIp(java.lang.String ip) {
        this.ip = ip;
    }


    /**
     * Gets the c value for this GetQuoteInsurancesList.
     * 
     * @return c
     */
    public java.lang.String getC() {
        return c;
    }


    /**
     * Sets the c value for this GetQuoteInsurancesList.
     * 
     * @param c
     */
    public void setC(java.lang.String c) {
        this.c = c;
    }


    /**
     * Gets the l value for this GetQuoteInsurancesList.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this GetQuoteInsurancesList.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the ci value for this GetQuoteInsurancesList.
     * 
     * @return ci
     */
    public java.lang.String getCi() {
        return ci;
    }


    /**
     * Sets the ci value for this GetQuoteInsurancesList.
     * 
     * @param ci
     */
    public void setCi(java.lang.String ci) {
        this.ci = ci;
    }


    /**
     * Gets the sd value for this GetQuoteInsurancesList.
     * 
     * @return sd
     */
    public java.lang.String getSd() {
        return sd;
    }


    /**
     * Sets the sd value for this GetQuoteInsurancesList.
     * 
     * @param sd
     */
    public void setSd(java.lang.String sd) {
        this.sd = sd;
    }


    /**
     * Gets the at value for this GetQuoteInsurancesList.
     * 
     * @return at
     */
    public java.lang.String getAt() {
        return at;
    }


    /**
     * Sets the at value for this GetQuoteInsurancesList.
     * 
     * @param at
     */
    public void setAt(java.lang.String at) {
        this.at = at;
    }


    /**
     * Gets the ki value for this GetQuoteInsurancesList.
     * 
     * @return ki
     */
    public java.lang.String getKi() {
        return ki;
    }


    /**
     * Sets the ki value for this GetQuoteInsurancesList.
     * 
     * @param ki
     */
    public void setKi(java.lang.String ki) {
        this.ki = ki;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteInsurancesList)) return false;
        GetQuoteInsurancesList other = (GetQuoteInsurancesList) obj;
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
            ((this.ci==null && other.getCi()==null) || 
             (this.ci!=null &&
              this.ci.equals(other.getCi()))) &&
            ((this.sd==null && other.getSd()==null) || 
             (this.sd!=null &&
              this.sd.equals(other.getSd()))) &&
            ((this.at==null && other.getAt()==null) || 
             (this.at!=null &&
              this.at.equals(other.getAt()))) &&
            ((this.ki==null && other.getKi()==null) || 
             (this.ki!=null &&
              this.ki.equals(other.getKi())));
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
        if (getCi() != null) {
            _hashCode += getCi().hashCode();
        }
        if (getSd() != null) {
            _hashCode += getSd().hashCode();
        }
        if (getAt() != null) {
            _hashCode += getAt().hashCode();
        }
        if (getKi() != null) {
            _hashCode += getKi().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteInsurancesList.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteInsurancesList"));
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
        elemField.setFieldName("ci");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ci"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sd");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "sd"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("at");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "at"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ki");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ki"));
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
