/**
 * CancelItineraryServices.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CancelItineraryServices  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String ip;

    private java.lang.String l;

    private java.lang.String c;

    private int bn;

    private int bc;

    private java.lang.String ch;

    private java.lang.String rc;

    private java.lang.String hash;

    private java.lang.String cu;

    private java.lang.String wc;

    public CancelItineraryServices() {
    }

    public CancelItineraryServices(
           java.lang.String a,
           java.lang.String ip,
           java.lang.String l,
           java.lang.String c,
           int bn,
           int bc,
           java.lang.String ch,
           java.lang.String rc,
           java.lang.String hash,
           java.lang.String cu,
           java.lang.String wc) {
           this.a = a;
           this.ip = ip;
           this.l = l;
           this.c = c;
           this.bn = bn;
           this.bc = bc;
           this.ch = ch;
           this.rc = rc;
           this.hash = hash;
           this.cu = cu;
           this.wc = wc;
    }


    /**
     * Gets the a value for this CancelItineraryServices.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this CancelItineraryServices.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the ip value for this CancelItineraryServices.
     * 
     * @return ip
     */
    public java.lang.String getIp() {
        return ip;
    }


    /**
     * Sets the ip value for this CancelItineraryServices.
     * 
     * @param ip
     */
    public void setIp(java.lang.String ip) {
        this.ip = ip;
    }


    /**
     * Gets the l value for this CancelItineraryServices.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this CancelItineraryServices.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the c value for this CancelItineraryServices.
     * 
     * @return c
     */
    public java.lang.String getC() {
        return c;
    }


    /**
     * Sets the c value for this CancelItineraryServices.
     * 
     * @param c
     */
    public void setC(java.lang.String c) {
        this.c = c;
    }


    /**
     * Gets the bn value for this CancelItineraryServices.
     * 
     * @return bn
     */
    public int getBn() {
        return bn;
    }


    /**
     * Sets the bn value for this CancelItineraryServices.
     * 
     * @param bn
     */
    public void setBn(int bn) {
        this.bn = bn;
    }


    /**
     * Gets the bc value for this CancelItineraryServices.
     * 
     * @return bc
     */
    public int getBc() {
        return bc;
    }


    /**
     * Sets the bc value for this CancelItineraryServices.
     * 
     * @param bc
     */
    public void setBc(int bc) {
        this.bc = bc;
    }


    /**
     * Gets the ch value for this CancelItineraryServices.
     * 
     * @return ch
     */
    public java.lang.String getCh() {
        return ch;
    }


    /**
     * Sets the ch value for this CancelItineraryServices.
     * 
     * @param ch
     */
    public void setCh(java.lang.String ch) {
        this.ch = ch;
    }


    /**
     * Gets the rc value for this CancelItineraryServices.
     * 
     * @return rc
     */
    public java.lang.String getRc() {
        return rc;
    }


    /**
     * Sets the rc value for this CancelItineraryServices.
     * 
     * @param rc
     */
    public void setRc(java.lang.String rc) {
        this.rc = rc;
    }


    /**
     * Gets the hash value for this CancelItineraryServices.
     * 
     * @return hash
     */
    public java.lang.String getHash() {
        return hash;
    }


    /**
     * Sets the hash value for this CancelItineraryServices.
     * 
     * @param hash
     */
    public void setHash(java.lang.String hash) {
        this.hash = hash;
    }


    /**
     * Gets the cu value for this CancelItineraryServices.
     * 
     * @return cu
     */
    public java.lang.String getCu() {
        return cu;
    }


    /**
     * Sets the cu value for this CancelItineraryServices.
     * 
     * @param cu
     */
    public void setCu(java.lang.String cu) {
        this.cu = cu;
    }


    /**
     * Gets the wc value for this CancelItineraryServices.
     * 
     * @return wc
     */
    public java.lang.String getWc() {
        return wc;
    }


    /**
     * Sets the wc value for this CancelItineraryServices.
     * 
     * @param wc
     */
    public void setWc(java.lang.String wc) {
        this.wc = wc;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CancelItineraryServices)) return false;
        CancelItineraryServices other = (CancelItineraryServices) obj;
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
            ((this.l==null && other.getL()==null) || 
             (this.l!=null &&
              this.l.equals(other.getL()))) &&
            ((this.c==null && other.getC()==null) || 
             (this.c!=null &&
              this.c.equals(other.getC()))) &&
            this.bn == other.getBn() &&
            this.bc == other.getBc() &&
            ((this.ch==null && other.getCh()==null) || 
             (this.ch!=null &&
              this.ch.equals(other.getCh()))) &&
            ((this.rc==null && other.getRc()==null) || 
             (this.rc!=null &&
              this.rc.equals(other.getRc()))) &&
            ((this.hash==null && other.getHash()==null) || 
             (this.hash!=null &&
              this.hash.equals(other.getHash()))) &&
            ((this.cu==null && other.getCu()==null) || 
             (this.cu!=null &&
              this.cu.equals(other.getCu()))) &&
            ((this.wc==null && other.getWc()==null) || 
             (this.wc!=null &&
              this.wc.equals(other.getWc())));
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
        if (getL() != null) {
            _hashCode += getL().hashCode();
        }
        if (getC() != null) {
            _hashCode += getC().hashCode();
        }
        _hashCode += getBn();
        _hashCode += getBc();
        if (getCh() != null) {
            _hashCode += getCh().hashCode();
        }
        if (getRc() != null) {
            _hashCode += getRc().hashCode();
        }
        if (getHash() != null) {
            _hashCode += getHash().hashCode();
        }
        if (getCu() != null) {
            _hashCode += getCu().hashCode();
        }
        if (getWc() != null) {
            _hashCode += getWc().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CancelItineraryServices.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">CancelItineraryServices"));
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
        elemField.setFieldName("bn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bn"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bc");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "bc"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ch");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rc");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "rc"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "hash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cu");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "cu"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("wc");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "wc"));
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
