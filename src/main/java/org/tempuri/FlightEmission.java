/**
 * FlightEmission.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightEmission  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private java.lang.String airline;

    private float amount;

    private org.tempuri.TypeCabotage cabotage;

    private java.lang.String country;

    private org.tempuri.DealType dealType;

    private float maxAmount;

    private float minAmount;

    private int otherService;

    private java.lang.String pseudocode;

    public FlightEmission() {
    }

    public FlightEmission(
           int id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String airline,
           float amount,
           org.tempuri.TypeCabotage cabotage,
           java.lang.String country,
           org.tempuri.DealType dealType,
           float maxAmount,
           float minAmount,
           int otherService,
           java.lang.String pseudocode) {
        super(
            id,
            name,
            description);
        this.airline = airline;
        this.amount = amount;
        this.cabotage = cabotage;
        this.country = country;
        this.dealType = dealType;
        this.maxAmount = maxAmount;
        this.minAmount = minAmount;
        this.otherService = otherService;
        this.pseudocode = pseudocode;
    }


    /**
     * Gets the airline value for this FlightEmission.
     * 
     * @return airline
     */
    public java.lang.String getAirline() {
        return airline;
    }


    /**
     * Sets the airline value for this FlightEmission.
     * 
     * @param airline
     */
    public void setAirline(java.lang.String airline) {
        this.airline = airline;
    }


    /**
     * Gets the amount value for this FlightEmission.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this FlightEmission.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the cabotage value for this FlightEmission.
     * 
     * @return cabotage
     */
    public org.tempuri.TypeCabotage getCabotage() {
        return cabotage;
    }


    /**
     * Sets the cabotage value for this FlightEmission.
     * 
     * @param cabotage
     */
    public void setCabotage(org.tempuri.TypeCabotage cabotage) {
        this.cabotage = cabotage;
    }


    /**
     * Gets the country value for this FlightEmission.
     * 
     * @return country
     */
    public java.lang.String getCountry() {
        return country;
    }


    /**
     * Sets the country value for this FlightEmission.
     * 
     * @param country
     */
    public void setCountry(java.lang.String country) {
        this.country = country;
    }


    /**
     * Gets the dealType value for this FlightEmission.
     * 
     * @return dealType
     */
    public org.tempuri.DealType getDealType() {
        return dealType;
    }


    /**
     * Sets the dealType value for this FlightEmission.
     * 
     * @param dealType
     */
    public void setDealType(org.tempuri.DealType dealType) {
        this.dealType = dealType;
    }


    /**
     * Gets the maxAmount value for this FlightEmission.
     * 
     * @return maxAmount
     */
    public float getMaxAmount() {
        return maxAmount;
    }


    /**
     * Sets the maxAmount value for this FlightEmission.
     * 
     * @param maxAmount
     */
    public void setMaxAmount(float maxAmount) {
        this.maxAmount = maxAmount;
    }


    /**
     * Gets the minAmount value for this FlightEmission.
     * 
     * @return minAmount
     */
    public float getMinAmount() {
        return minAmount;
    }


    /**
     * Sets the minAmount value for this FlightEmission.
     * 
     * @param minAmount
     */
    public void setMinAmount(float minAmount) {
        this.minAmount = minAmount;
    }


    /**
     * Gets the otherService value for this FlightEmission.
     * 
     * @return otherService
     */
    public int getOtherService() {
        return otherService;
    }


    /**
     * Sets the otherService value for this FlightEmission.
     * 
     * @param otherService
     */
    public void setOtherService(int otherService) {
        this.otherService = otherService;
    }


    /**
     * Gets the pseudocode value for this FlightEmission.
     * 
     * @return pseudocode
     */
    public java.lang.String getPseudocode() {
        return pseudocode;
    }


    /**
     * Sets the pseudocode value for this FlightEmission.
     * 
     * @param pseudocode
     */
    public void setPseudocode(java.lang.String pseudocode) {
        this.pseudocode = pseudocode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightEmission)) return false;
        FlightEmission other = (FlightEmission) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.airline==null && other.getAirline()==null) || 
             (this.airline!=null &&
              this.airline.equals(other.getAirline()))) &&
            this.amount == other.getAmount() &&
            ((this.cabotage==null && other.getCabotage()==null) || 
             (this.cabotage!=null &&
              this.cabotage.equals(other.getCabotage()))) &&
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.dealType==null && other.getDealType()==null) || 
             (this.dealType!=null &&
              this.dealType.equals(other.getDealType()))) &&
            this.maxAmount == other.getMaxAmount() &&
            this.minAmount == other.getMinAmount() &&
            this.otherService == other.getOtherService() &&
            ((this.pseudocode==null && other.getPseudocode()==null) || 
             (this.pseudocode!=null &&
              this.pseudocode.equals(other.getPseudocode())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getAirline() != null) {
            _hashCode += getAirline().hashCode();
        }
        _hashCode += new Float(getAmount()).hashCode();
        if (getCabotage() != null) {
            _hashCode += getCabotage().hashCode();
        }
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getDealType() != null) {
            _hashCode += getDealType().hashCode();
        }
        _hashCode += new Float(getMaxAmount()).hashCode();
        _hashCode += new Float(getMinAmount()).hashCode();
        _hashCode += getOtherService();
        if (getPseudocode() != null) {
            _hashCode += getPseudocode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightEmission.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightEmission"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airline");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cabotage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cabotage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TypeCabotage"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dealType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DealType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DealType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("maxAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MaxAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherService");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "OtherService"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pseudocode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Pseudocode"));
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
