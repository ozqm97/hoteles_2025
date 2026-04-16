/**
 * GetItinerary.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetItinerary  implements java.io.Serializable {
    private java.lang.String a;

    private java.lang.String c;

    private java.lang.String l;

    private int bn;

    private java.lang.String e;

    private java.lang.String hash;

    public GetItinerary() {
    }

    public GetItinerary(
           java.lang.String a,
           java.lang.String c,
           java.lang.String l,
           int bn,
           java.lang.String e,
           java.lang.String hash) {
           this.a = a;
           this.c = c;
           this.l = l;
           this.bn = bn;
           this.e = e;
           this.hash = hash;
    }


    /**
     * Gets the a value for this GetItinerary.
     * 
     * @return a
     */
    public java.lang.String getA() {
        return a;
    }


    /**
     * Sets the a value for this GetItinerary.
     * 
     * @param a
     */
    public void setA(java.lang.String a) {
        this.a = a;
    }


    /**
     * Gets the c value for this GetItinerary.
     * 
     * @return c
     */
    public java.lang.String getC() {
        return c;
    }


    /**
     * Sets the c value for this GetItinerary.
     * 
     * @param c
     */
    public void setC(java.lang.String c) {
        this.c = c;
    }


    /**
     * Gets the l value for this GetItinerary.
     * 
     * @return l
     */
    public java.lang.String getL() {
        return l;
    }


    /**
     * Sets the l value for this GetItinerary.
     * 
     * @param l
     */
    public void setL(java.lang.String l) {
        this.l = l;
    }


    /**
     * Gets the bn value for this GetItinerary.
     * 
     * @return bn
     */
    public int getBn() {
        return bn;
    }


    /**
     * Sets the bn value for this GetItinerary.
     * 
     * @param bn
     */
    public void setBn(int bn) {
        this.bn = bn;
    }


    /**
     * Gets the e value for this GetItinerary.
     * 
     * @return e
     */
    public java.lang.String getE() {
        return e;
    }


    /**
     * Sets the e value for this GetItinerary.
     * 
     * @param e
     */
    public void setE(java.lang.String e) {
        this.e = e;
    }


    /**
     * Gets the hash value for this GetItinerary.
     * 
     * @return hash
     */
    public java.lang.String getHash() {
        return hash;
    }


    /**
     * Sets the hash value for this GetItinerary.
     * 
     * @param hash
     */
    public void setHash(java.lang.String hash) {
        this.hash = hash;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetItinerary)) return false;
        GetItinerary other = (GetItinerary) obj;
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
            ((this.l==null && other.getL()==null) || 
             (this.l!=null &&
              this.l.equals(other.getL()))) &&
            this.bn == other.getBn() &&
            ((this.e==null && other.getE()==null) || 
             (this.e!=null &&
              this.e.equals(other.getE()))) &&
            ((this.hash==null && other.getHash()==null) || 
             (this.hash!=null &&
              this.hash.equals(other.getHash())));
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
        if (getL() != null) {
            _hashCode += getL().hashCode();
        }
        _hashCode += getBn();
        if (getE() != null) {
            _hashCode += getE().hashCode();
        }
        if (getHash() != null) {
            _hashCode += getHash().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetItinerary.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetItinerary"));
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
        elemField.setFieldName("l");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "l"));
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
        elemField.setFieldName("e");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "e"));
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
