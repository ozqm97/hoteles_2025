/**
 * JPSOAP_hotelRatePlanTax.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_hotelRatePlanTax  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervals date;

    private es.juniper.www.webservice._2007.JPSOAP_Ages ages;

    private int code;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_TaxTypes type;  // attribute

    private double amount;  // attribute

    private boolean isFix;  // attribute

    private java.lang.String currency;  // attribute

    private boolean comissionable;  // attribute

    private boolean cancellationCharges;  // attribute

    private boolean includedTaxes;  // attribute

    private double infantAmount;  // attribute

    private double childAAmount;  // attribute

    private double childBAmount;  // attribute

    public JPSOAP_hotelRatePlanTax() {
    }

    public JPSOAP_hotelRatePlanTax(
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals date,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           int code,
           es.juniper.www.webservice._2007.JPSOAP_TaxTypes type,
           double amount,
           boolean isFix,
           java.lang.String currency,
           boolean comissionable,
           boolean cancellationCharges,
           boolean includedTaxes,
           double infantAmount,
           double childAAmount,
           double childBAmount) {
           this.name = name;
           this.date = date;
           this.ages = ages;
           this.code = code;
           this.type = type;
           this.amount = amount;
           this.isFix = isFix;
           this.currency = currency;
           this.comissionable = comissionable;
           this.cancellationCharges = cancellationCharges;
           this.includedTaxes = includedTaxes;
           this.infantAmount = infantAmount;
           this.childAAmount = childAAmount;
           this.childBAmount = childBAmount;
    }


    /**
     * Gets the name value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the date value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return date
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervals getDate() {
        return date;
    }


    /**
     * Sets the date value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param date
     */
    public void setDate(es.juniper.www.webservice._2007.JPSOAP_DateIntervals date) {
        this.date = date;
    }


    /**
     * Gets the ages value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return ages
     */
    public es.juniper.www.webservice._2007.JPSOAP_Ages getAges() {
        return ages;
    }


    /**
     * Sets the ages value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param ages
     */
    public void setAges(es.juniper.www.webservice._2007.JPSOAP_Ages ages) {
        this.ages = ages;
    }


    /**
     * Gets the code value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the type value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JPSOAP_TaxTypes getType() {
        return type;
    }


    /**
     * Sets the type value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JPSOAP_TaxTypes type) {
        this.type = type;
    }


    /**
     * Gets the amount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return amount
     */
    public double getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param amount
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }


    /**
     * Gets the isFix value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return isFix
     */
    public boolean isIsFix() {
        return isFix;
    }


    /**
     * Sets the isFix value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param isFix
     */
    public void setIsFix(boolean isFix) {
        this.isFix = isFix;
    }


    /**
     * Gets the currency value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the comissionable value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return comissionable
     */
    public boolean isComissionable() {
        return comissionable;
    }


    /**
     * Sets the comissionable value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param comissionable
     */
    public void setComissionable(boolean comissionable) {
        this.comissionable = comissionable;
    }


    /**
     * Gets the cancellationCharges value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return cancellationCharges
     */
    public boolean isCancellationCharges() {
        return cancellationCharges;
    }


    /**
     * Sets the cancellationCharges value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param cancellationCharges
     */
    public void setCancellationCharges(boolean cancellationCharges) {
        this.cancellationCharges = cancellationCharges;
    }


    /**
     * Gets the includedTaxes value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return includedTaxes
     */
    public boolean isIncludedTaxes() {
        return includedTaxes;
    }


    /**
     * Sets the includedTaxes value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param includedTaxes
     */
    public void setIncludedTaxes(boolean includedTaxes) {
        this.includedTaxes = includedTaxes;
    }


    /**
     * Gets the infantAmount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return infantAmount
     */
    public double getInfantAmount() {
        return infantAmount;
    }


    /**
     * Sets the infantAmount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param infantAmount
     */
    public void setInfantAmount(double infantAmount) {
        this.infantAmount = infantAmount;
    }


    /**
     * Gets the childAAmount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return childAAmount
     */
    public double getChildAAmount() {
        return childAAmount;
    }


    /**
     * Sets the childAAmount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param childAAmount
     */
    public void setChildAAmount(double childAAmount) {
        this.childAAmount = childAAmount;
    }


    /**
     * Gets the childBAmount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @return childBAmount
     */
    public double getChildBAmount() {
        return childBAmount;
    }


    /**
     * Sets the childBAmount value for this JPSOAP_hotelRatePlanTax.
     * 
     * @param childBAmount
     */
    public void setChildBAmount(double childBAmount) {
        this.childBAmount = childBAmount;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_hotelRatePlanTax)) return false;
        JPSOAP_hotelRatePlanTax other = (JPSOAP_hotelRatePlanTax) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            ((this.ages==null && other.getAges()==null) || 
             (this.ages!=null &&
              this.ages.equals(other.getAges()))) &&
            this.code == other.getCode() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.amount == other.getAmount() &&
            this.isFix == other.isIsFix() &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            this.comissionable == other.isComissionable() &&
            this.cancellationCharges == other.isCancellationCharges() &&
            this.includedTaxes == other.isIncludedTaxes() &&
            this.infantAmount == other.getInfantAmount() &&
            this.childAAmount == other.getChildAAmount() &&
            this.childBAmount == other.getChildBAmount();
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        if (getAges() != null) {
            _hashCode += getAges().hashCode();
        }
        _hashCode += getCode();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += new Double(getAmount()).hashCode();
        _hashCode += (isIsFix() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        _hashCode += (isComissionable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isCancellationCharges() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIncludedTaxes() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Double(getInfantAmount()).hashCode();
        _hashCode += new Double(getChildAAmount()).hashCode();
        _hashCode += new Double(getChildBAmount()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_hotelRatePlanTax.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanTax"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_TaxTypes"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("amount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Amount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isFix");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsFix"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Currency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("comissionable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Comissionable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cancellationCharges");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CancellationCharges"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("includedTaxes");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IncludedTaxes"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("infantAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "InfantAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("childAAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ChildAAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("childBAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ChildBAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("date");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages"));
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
