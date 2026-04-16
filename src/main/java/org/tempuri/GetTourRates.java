/**
 * GetTourRates.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetTourRates  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String l;

    private java.lang.String c;

    private java.lang.String ip;

    private java.lang.String tsi;

    private java.lang.String ti;

    private java.lang.String d;

    private java.lang.String sd;

    private java.lang.String ed;

    private java.lang.String at;

    private java.lang.String ki;

    public GetTourRates() {
    }

    public GetTourRates(
           java.lang.String a,
           java.lang.String l,
           java.lang.String c,
           java.lang.String ip,
           java.lang.String tsi,
           java.lang.String ti,
           java.lang.String d,
           java.lang.String sd,
           java.lang.String ed,
           java.lang.String at,
           java.lang.String ki) {
           this.a = a;
           this.l = l;
           this.c = c;
           this.ip = ip;
           this.tsi = tsi;
           this.ti = ti;
           this.d = d;
           this.sd = sd;
           this.ed = ed;
           this.at = at;
           this.ki = ki;
    }


    /**
     * Gets the a value for this GetTourRates.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this GetTourRates.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the l value for this GetTourRates.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this GetTourRates.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the c value for this GetTourRates.
     * 
     * @return c
     */
    public java.lang.String getC() {
        return c;
    }


    /**
     * Sets the c value for this GetTourRates.
     * 
     * @param c
     */
    public void setC(java.lang.String c) {
        this.c = c;
    }


    /**
     * Gets the ip value for this GetTourRates.
     * 
     * @return ip
     */
    public java.lang.String getIp() {
        return ip;
    }


    /**
     * Sets the ip value for this GetTourRates.
     * 
     * @param ip
     */
    public void setIp(java.lang.String ip) {
        this.ip = ip;
    }


    /**
     * Gets the tsi value for this GetTourRates.
     * 
     * @return tsi
     */
    public java.lang.String getTsi() {
        return tsi;
    }


    /**
     * Sets the tsi value for this GetTourRates.
     * 
     * @param tsi
     */
    public void setTsi(java.lang.String tsi) {
        this.tsi = tsi;
    }


    /**
     * Gets the ti value for this GetTourRates.
     * 
     * @return ti
     */
    public java.lang.String getTi() {
        return ti;
    }


    /**
     * Sets the ti value for this GetTourRates.
     * 
     * @param ti
     */
    public void setTi(java.lang.String ti) {
        this.ti = ti;
    }


    /**
     * Gets the d value for this GetTourRates.
     * 
     * @return d
     */
    public java.lang.String getD() {
        return d;
    }


    /**
     * Sets the d value for this GetTourRates.
     * 
     * @param d
     */
    public void setD(java.lang.String d) {
        this.d = d;
    }


    /**
     * Gets the sd value for this GetTourRates.
     * 
     * @return sd
     */
    public java.lang.String getSd() {
        return sd;
    }


    /**
     * Sets the sd value for this GetTourRates.
     * 
     * @param sd
     */
    public void setSd(java.lang.String sd) {
        this.sd = sd;
    }


    /**
     * Gets the ed value for this GetTourRates.
     * 
     * @return ed
     */
    public java.lang.String getEd() {
        return ed;
    }


    /**
     * Sets the ed value for this GetTourRates.
     * 
     * @param ed
     */
    public void setEd(java.lang.String ed) {
        this.ed = ed;
    }


    /**
     * Gets the at value for this GetTourRates.
     * 
     * @return at
     */
    public java.lang.String getAt() {
        return at;
    }


    /**
     * Sets the at value for this GetTourRates.
     * 
     * @param at
     */
    public void setAt(java.lang.String at) {
        this.at = at;
    }


    /**
     * Gets the ki value for this GetTourRates.
     * 
     * @return ki
     */
    public java.lang.String getKi() {
        return ki;
    }


    /**
     * Sets the ki value for this GetTourRates.
     * 
     * @param ki
     */
    public void setKi(java.lang.String ki) {
        this.ki = ki;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetTourRates)) return false;
        GetTourRates other = (GetTourRates) obj;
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
            ((this.c==null && other.getC()==null) || 
             (this.c!=null &&
              this.c.equals(other.getC()))) &&
            ((this.ip==null && other.getIp()==null) || 
             (this.ip!=null &&
              this.ip.equals(other.getIp()))) &&
            ((this.tsi==null && other.getTsi()==null) || 
             (this.tsi!=null &&
              this.tsi.equals(other.getTsi()))) &&
            ((this.ti==null && other.getTi()==null) || 
             (this.ti!=null &&
              this.ti.equals(other.getTi()))) &&
            ((this.d==null && other.getD()==null) || 
             (this.d!=null &&
              this.d.equals(other.getD()))) &&
            ((this.sd==null && other.getSd()==null) || 
             (this.sd!=null &&
              this.sd.equals(other.getSd()))) &&
            ((this.ed==null && other.getEd()==null) || 
             (this.ed!=null &&
              this.ed.equals(other.getEd()))) &&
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
        if (getL() != null) {
            _hashCode += getL().hashCode();
        }
        if (getC() != null) {
            _hashCode += getC().hashCode();
        }
        if (getIp() != null) {
            _hashCode += getIp().hashCode();
        }
        if (getTsi() != null) {
            _hashCode += getTsi().hashCode();
        }
        if (getTi() != null) {
            _hashCode += getTi().hashCode();
        }
        if (getD() != null) {
            _hashCode += getD().hashCode();
        }
        if (getSd() != null) {
            _hashCode += getSd().hashCode();
        }
        if (getEd() != null) {
            _hashCode += getEd().hashCode();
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
        new org.apache.axis.description.TypeDesc(GetTourRates.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetTourRates"));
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
        elemField.setFieldName("c");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "c"));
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
        elemField.setFieldName("tsi");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "tsi"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ti");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ti"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("d");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "d"));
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
        elemField.setFieldName("ed");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ed"));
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
