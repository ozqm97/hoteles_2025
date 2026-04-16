/**
 * AgencyRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AgencyRate  implements java.io.Serializable {
    private double agencyPublic;

    private double grossAgencyPublic;

    private org.tempuri.AgencyPaxRate agencyPaxRate;

    public AgencyRate() {
    }

    public AgencyRate(
           float agencyPublic,
           float grossAgencyPublic,
           org.tempuri.AgencyPaxRate agencyPaxRate) {
           this.agencyPublic = agencyPublic;
           this.grossAgencyPublic = grossAgencyPublic;
           this.agencyPaxRate = agencyPaxRate;
    }


    /**
     * Gets the agencyPublic value for this AgencyRate.
     * 
     * @return agencyPublic
     */
    public double getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this AgencyRate.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(double agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the grossAgencyPublic value for this AgencyRate.
     * 
     * @return grossAgencyPublic
     */
    public double getGrossAgencyPublic() {
        return grossAgencyPublic;
    }


    /**
     * Sets the grossAgencyPublic value for this AgencyRate.
     * 
     * @param grossAgencyPublic
     */
    public void setGrossAgencyPublic(double grossAgencyPublic) {
        this.grossAgencyPublic = grossAgencyPublic;
    }


    /**
     * Gets the agencyPaxRate value for this AgencyRate.
     * 
     * @return agencyPaxRate
     */
    public org.tempuri.AgencyPaxRate getAgencyPaxRate() {
        return agencyPaxRate;
    }


    /**
     * Sets the agencyPaxRate value for this AgencyRate.
     * 
     * @param agencyPaxRate
     */
    public void setAgencyPaxRate(org.tempuri.AgencyPaxRate agencyPaxRate) {
        this.agencyPaxRate = agencyPaxRate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AgencyRate)) return false;
        AgencyRate other = (AgencyRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.agencyPublic == other.getAgencyPublic() &&
            this.grossAgencyPublic == other.getGrossAgencyPublic() &&
            ((this.agencyPaxRate==null && other.getAgencyPaxRate()==null) || 
             (this.agencyPaxRate!=null &&
              this.agencyPaxRate.equals(other.getAgencyPaxRate())));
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
        _hashCode += new Float(getAgencyPublic()).hashCode();
        _hashCode += new Float(getGrossAgencyPublic()).hashCode();
        if (getAgencyPaxRate() != null) {
            _hashCode += getAgencyPaxRate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AgencyRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossAgencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossAgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyPaxRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPaxRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPaxRate"));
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
