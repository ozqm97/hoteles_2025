/**
 * FlightPaxRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightPaxRate  implements java.io.Serializable {
    private org.tempuri.AncillaryDetail[] ancilliariesRate;

    private org.tempuri.DutyList duties;

    private org.tempuri.TaxList taxesRate;

    private float agencyPublic;  // attribute

    private float emissionAmount;  // attribute

    private float grossAgencyPublic;  // attribute

    private float grossNetRate;  // attribute

    private float grossTotalRate;  // attribute

    private java.lang.String interfacePaxType;  // attribute

    private float netRate;  // attribute

    private int quantity;  // attribute

    private float totalRate;  // attribute

    private org.tempuri.PassengerType type;  // attribute

    public FlightPaxRate() {
    }

    public FlightPaxRate(
           org.tempuri.AncillaryDetail[] ancilliariesRate,
           org.tempuri.DutyList duties,
           org.tempuri.TaxList taxesRate,
           float agencyPublic,
           float emissionAmount,
           float grossAgencyPublic,
           float grossNetRate,
           float grossTotalRate,
           java.lang.String interfacePaxType,
           float netRate,
           int quantity,
           float totalRate,
           org.tempuri.PassengerType type) {
           this.ancilliariesRate = ancilliariesRate;
           this.duties = duties;
           this.taxesRate = taxesRate;
           this.agencyPublic = agencyPublic;
           this.emissionAmount = emissionAmount;
           this.grossAgencyPublic = grossAgencyPublic;
           this.grossNetRate = grossNetRate;
           this.grossTotalRate = grossTotalRate;
           this.interfacePaxType = interfacePaxType;
           this.netRate = netRate;
           this.quantity = quantity;
           this.totalRate = totalRate;
           this.type = type;
    }


    /**
     * Gets the ancilliariesRate value for this FlightPaxRate.
     * 
     * @return ancilliariesRate
     */
    public org.tempuri.AncillaryDetail[] getAncilliariesRate() {
        return ancilliariesRate;
    }


    /**
     * Sets the ancilliariesRate value for this FlightPaxRate.
     * 
     * @param ancilliariesRate
     */
    public void setAncilliariesRate(org.tempuri.AncillaryDetail[] ancilliariesRate) {
        this.ancilliariesRate = ancilliariesRate;
    }


    /**
     * Gets the duties value for this FlightPaxRate.
     * 
     * @return duties
     */
    public org.tempuri.DutyList getDuties() {
        return duties;
    }


    /**
     * Sets the duties value for this FlightPaxRate.
     * 
     * @param duties
     */
    public void setDuties(org.tempuri.DutyList duties) {
        this.duties = duties;
    }


    /**
     * Gets the taxesRate value for this FlightPaxRate.
     * 
     * @return taxesRate
     */
    public org.tempuri.TaxList getTaxesRate() {
        return taxesRate;
    }


    /**
     * Sets the taxesRate value for this FlightPaxRate.
     * 
     * @param taxesRate
     */
    public void setTaxesRate(org.tempuri.TaxList taxesRate) {
        this.taxesRate = taxesRate;
    }


    /**
     * Gets the agencyPublic value for this FlightPaxRate.
     * 
     * @return agencyPublic
     */
    public float getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this FlightPaxRate.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(float agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the emissionAmount value for this FlightPaxRate.
     * 
     * @return emissionAmount
     */
    public float getEmissionAmount() {
        return emissionAmount;
    }


    /**
     * Sets the emissionAmount value for this FlightPaxRate.
     * 
     * @param emissionAmount
     */
    public void setEmissionAmount(float emissionAmount) {
        this.emissionAmount = emissionAmount;
    }


    /**
     * Gets the grossAgencyPublic value for this FlightPaxRate.
     * 
     * @return grossAgencyPublic
     */
    public float getGrossAgencyPublic() {
        return grossAgencyPublic;
    }


    /**
     * Sets the grossAgencyPublic value for this FlightPaxRate.
     * 
     * @param grossAgencyPublic
     */
    public void setGrossAgencyPublic(float grossAgencyPublic) {
        this.grossAgencyPublic = grossAgencyPublic;
    }


    /**
     * Gets the grossNetRate value for this FlightPaxRate.
     * 
     * @return grossNetRate
     */
    public float getGrossNetRate() {
        return grossNetRate;
    }


    /**
     * Sets the grossNetRate value for this FlightPaxRate.
     * 
     * @param grossNetRate
     */
    public void setGrossNetRate(float grossNetRate) {
        this.grossNetRate = grossNetRate;
    }


    /**
     * Gets the grossTotalRate value for this FlightPaxRate.
     * 
     * @return grossTotalRate
     */
    public float getGrossTotalRate() {
        return grossTotalRate;
    }


    /**
     * Sets the grossTotalRate value for this FlightPaxRate.
     * 
     * @param grossTotalRate
     */
    public void setGrossTotalRate(float grossTotalRate) {
        this.grossTotalRate = grossTotalRate;
    }


    /**
     * Gets the interfacePaxType value for this FlightPaxRate.
     * 
     * @return interfacePaxType
     */
    public java.lang.String getInterfacePaxType() {
        return interfacePaxType;
    }


    /**
     * Sets the interfacePaxType value for this FlightPaxRate.
     * 
     * @param interfacePaxType
     */
    public void setInterfacePaxType(java.lang.String interfacePaxType) {
        this.interfacePaxType = interfacePaxType;
    }


    /**
     * Gets the netRate value for this FlightPaxRate.
     * 
     * @return netRate
     */
    public float getNetRate() {
        return netRate;
    }


    /**
     * Sets the netRate value for this FlightPaxRate.
     * 
     * @param netRate
     */
    public void setNetRate(float netRate) {
        this.netRate = netRate;
    }


    /**
     * Gets the quantity value for this FlightPaxRate.
     * 
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }


    /**
     * Sets the quantity value for this FlightPaxRate.
     * 
     * @param quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    /**
     * Gets the totalRate value for this FlightPaxRate.
     * 
     * @return totalRate
     */
    public float getTotalRate() {
        return totalRate;
    }


    /**
     * Sets the totalRate value for this FlightPaxRate.
     * 
     * @param totalRate
     */
    public void setTotalRate(float totalRate) {
        this.totalRate = totalRate;
    }


    /**
     * Gets the type value for this FlightPaxRate.
     * 
     * @return type
     */
    public org.tempuri.PassengerType getType() {
        return type;
    }


    /**
     * Sets the type value for this FlightPaxRate.
     * 
     * @param type
     */
    public void setType(org.tempuri.PassengerType type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightPaxRate)) return false;
        FlightPaxRate other = (FlightPaxRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.ancilliariesRate==null && other.getAncilliariesRate()==null) || 
             (this.ancilliariesRate!=null &&
              java.util.Arrays.equals(this.ancilliariesRate, other.getAncilliariesRate()))) &&
            ((this.duties==null && other.getDuties()==null) || 
             (this.duties!=null &&
              this.duties.equals(other.getDuties()))) &&
            ((this.taxesRate==null && other.getTaxesRate()==null) || 
             (this.taxesRate!=null &&
              this.taxesRate.equals(other.getTaxesRate()))) &&
            this.agencyPublic == other.getAgencyPublic() &&
            this.emissionAmount == other.getEmissionAmount() &&
            this.grossAgencyPublic == other.getGrossAgencyPublic() &&
            this.grossNetRate == other.getGrossNetRate() &&
            this.grossTotalRate == other.getGrossTotalRate() &&
            ((this.interfacePaxType==null && other.getInterfacePaxType()==null) || 
             (this.interfacePaxType!=null &&
              this.interfacePaxType.equals(other.getInterfacePaxType()))) &&
            this.netRate == other.getNetRate() &&
            this.quantity == other.getQuantity() &&
            this.totalRate == other.getTotalRate() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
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
        if (getAncilliariesRate() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAncilliariesRate());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAncilliariesRate(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDuties() != null) {
            _hashCode += getDuties().hashCode();
        }
        if (getTaxesRate() != null) {
            _hashCode += getTaxesRate().hashCode();
        }
        _hashCode += new Float(getAgencyPublic()).hashCode();
        _hashCode += new Float(getEmissionAmount()).hashCode();
        _hashCode += new Float(getGrossAgencyPublic()).hashCode();
        _hashCode += new Float(getGrossNetRate()).hashCode();
        _hashCode += new Float(getGrossTotalRate()).hashCode();
        if (getInterfacePaxType() != null) {
            _hashCode += getInterfacePaxType().hashCode();
        }
        _hashCode += new Float(getNetRate()).hashCode();
        _hashCode += getQuantity();
        _hashCode += new Float(getTotalRate()).hashCode();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightPaxRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightPaxRate"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("agencyPublic");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AgencyPublic"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("emissionAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "EmissionAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("grossAgencyPublic");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GrossAgencyPublic"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("grossNetRate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GrossNetRate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("grossTotalRate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GrossTotalRate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("interfacePaxType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "InterfacePaxType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("netRate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NetRate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quantity");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Quantity"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("totalRate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TotalRate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PassengerType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ancilliariesRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AncilliariesRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxesRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxesRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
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
