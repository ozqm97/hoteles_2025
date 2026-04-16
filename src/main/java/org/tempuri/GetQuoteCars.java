/**
 * GetQuoteCars.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteCars  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String c;

    private java.lang.String sd;

    private java.lang.String ed;

    private java.lang.String p;

    private java.lang.String l;

    private java.lang.String ip;

    private java.lang.String sh;

    private java.lang.String eh;

    private java.lang.String xi;

    private java.lang.String d;

    public GetQuoteCars() {
    }

    public GetQuoteCars(
           java.lang.String a,
           java.lang.String c,
           java.lang.String sd,
           java.lang.String ed,
           java.lang.String p,
           java.lang.String l,
           java.lang.String ip,
           java.lang.String sh,
           java.lang.String eh,
           java.lang.String xi,
           java.lang.String d) {
           this.a = a;
           this.c = c;
           this.sd = sd;
           this.ed = ed;
           this.p = p;
           this.l = l;
           this.ip = ip;
           this.sh = sh;
           this.eh = eh;
           this.xi = xi;
           this.d = d;
    }


    /**
     * Gets the a value for this GetQuoteCars.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this GetQuoteCars.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the c value for this GetQuoteCars.
     * 
     * @return c
     */
    public java.lang.String getC() {
        return c;
    }


    /**
     * Sets the c value for this GetQuoteCars.
     * 
     * @param c
     */
    public void setC(java.lang.String c) {
        this.c = c;
    }


    /**
     * Gets the sd value for this GetQuoteCars.
     * 
     * @return sd
     */
    public java.lang.String getSd() {
        return sd;
    }


    /**
     * Sets the sd value for this GetQuoteCars.
     * 
     * @param sd
     */
    public void setSd(java.lang.String sd) {
        this.sd = sd;
    }


    /**
     * Gets the ed value for this GetQuoteCars.
     * 
     * @return ed
     */
    public java.lang.String getEd() {
        return ed;
    }


    /**
     * Sets the ed value for this GetQuoteCars.
     * 
     * @param ed
     */
    public void setEd(java.lang.String ed) {
        this.ed = ed;
    }


    /**
     * Gets the p value for this GetQuoteCars.
     * 
     * @return p
     */
    public java.lang.String getP() {
        return p;
    }


    /**
     * Sets the p value for this GetQuoteCars.
     * 
     * @param p
     */
    public void setP(java.lang.String p) {
        this.p = p;
    }


    /**
     * Gets the l value for this GetQuoteCars.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this GetQuoteCars.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the ip value for this GetQuoteCars.
     * 
     * @return ip
     */
    public java.lang.String getIp() {
        return ip;
    }


    /**
     * Sets the ip value for this GetQuoteCars.
     * 
     * @param ip
     */
    public void setIp(java.lang.String ip) {
        this.ip = ip;
    }


    /**
     * Gets the sh value for this GetQuoteCars.
     * 
     * @return sh
     */
    public java.lang.String getSh() {
        return sh;
    }


    /**
     * Sets the sh value for this GetQuoteCars.
     * 
     * @param sh
     */
    public void setSh(java.lang.String sh) {
        this.sh = sh;
    }


    /**
     * Gets the eh value for this GetQuoteCars.
     * 
     * @return eh
     */
    public java.lang.String getEh() {
        return eh;
    }


    /**
     * Sets the eh value for this GetQuoteCars.
     * 
     * @param eh
     */
    public void setEh(java.lang.String eh) {
        this.eh = eh;
    }


    /**
     * Gets the xi value for this GetQuoteCars.
     * 
     * @return xi
     */
    public java.lang.String getXi() {
        return xi;
    }


    /**
     * Sets the xi value for this GetQuoteCars.
     * 
     * @param xi
     */
    public void setXi(java.lang.String xi) {
        this.xi = xi;
    }


    /**
     * Gets the d value for this GetQuoteCars.
     * 
     * @return d
     */
    public java.lang.String getD() {
        return d;
    }


    /**
     * Sets the d value for this GetQuoteCars.
     * 
     * @param d
     */
    public void setD(java.lang.String d) {
        this.d = d;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteCars)) return false;
        GetQuoteCars other = (GetQuoteCars) obj;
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
            ((this.c==null && other.getC()==null) || 
             (this.c!=null &&
              this.c.equals(other.getC()))) &&
            ((this.sd==null && other.getSd()==null) || 
             (this.sd!=null &&
              this.sd.equals(other.getSd()))) &&
            ((this.ed==null && other.getEd()==null) || 
             (this.ed!=null &&
              this.ed.equals(other.getEd()))) &&
            ((this.p==null && other.getP()==null) || 
             (this.p!=null &&
              this.p.equals(other.getP()))) &&
            ((this.l==null && other.getL()==null) || 
             (this.l!=null &&
              this.l.equals(other.getL()))) &&
            ((this.ip==null && other.getIp()==null) || 
             (this.ip!=null &&
              this.ip.equals(other.getIp()))) &&
            ((this.sh==null && other.getSh()==null) || 
             (this.sh!=null &&
              this.sh.equals(other.getSh()))) &&
            ((this.eh==null && other.getEh()==null) || 
             (this.eh!=null &&
              this.eh.equals(other.getEh()))) &&
            ((this.xi==null && other.getXi()==null) || 
             (this.xi!=null &&
              this.xi.equals(other.getXi()))) &&
            ((this.d==null && other.getD()==null) || 
             (this.d!=null &&
              this.d.equals(other.getD())));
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
        if (getC() != null) {
            _hashCode += getC().hashCode();
        }
        if (getSd() != null) {
            _hashCode += getSd().hashCode();
        }
        if (getEd() != null) {
            _hashCode += getEd().hashCode();
        }
        if (getP() != null) {
            _hashCode += getP().hashCode();
        }
        if (getL() != null) {
            _hashCode += getL().hashCode();
        }
        if (getIp() != null) {
            _hashCode += getIp().hashCode();
        }
        if (getSh() != null) {
            _hashCode += getSh().hashCode();
        }
        if (getEh() != null) {
            _hashCode += getEh().hashCode();
        }
        if (getXi() != null) {
            _hashCode += getXi().hashCode();
        }
        if (getD() != null) {
            _hashCode += getD().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteCars.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteCars"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("a");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "a"));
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
        elemField.setFieldName("p");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "p"));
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
        elemField.setFieldName("sh");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "sh"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("eh");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "eh"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("xi");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "xi"));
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
