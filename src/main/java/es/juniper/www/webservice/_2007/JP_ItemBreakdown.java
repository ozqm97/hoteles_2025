/**
 * JP_ItemBreakdown.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ItemBreakdown  implements java.io.Serializable {
    private double amount;  // attribute

    private java.util.Date date;  // attribute

    private int quantity;  // attribute

    private int days;  // attribute

    private java.lang.String paxType;  // attribute

    private int ttaCode;  // attribute

    private double supplierAmount;  // attribute

    private java.lang.String supplierCurrency;  // attribute

    private java.lang.String source;  // attribute

    public JP_ItemBreakdown() {
    }

    public JP_ItemBreakdown(
           double amount,
           java.util.Date date,
           int quantity,
           int days,
           java.lang.String paxType,
           int ttaCode,
           double supplierAmount,
           java.lang.String supplierCurrency,
           java.lang.String source) {
           this.amount = amount;
           this.date = date;
           this.quantity = quantity;
           this.days = days;
           this.paxType = paxType;
           this.ttaCode = ttaCode;
           this.supplierAmount = supplierAmount;
           this.supplierCurrency = supplierCurrency;
           this.source = source;
    }


    /**
     * Gets the amount value for this JP_ItemBreakdown.
     * 
     * @return amount
     */
    public double getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this JP_ItemBreakdown.
     * 
     * @param amount
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }


    /**
     * Gets the date value for this JP_ItemBreakdown.
     * 
     * @return date
     */
    public java.util.Date getDate() {
        return date;
    }


    /**
     * Sets the date value for this JP_ItemBreakdown.
     * 
     * @param date
     */
    public void setDate(java.util.Date date) {
        this.date = date;
    }


    /**
     * Gets the quantity value for this JP_ItemBreakdown.
     * 
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }


    /**
     * Sets the quantity value for this JP_ItemBreakdown.
     * 
     * @param quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    /**
     * Gets the days value for this JP_ItemBreakdown.
     * 
     * @return days
     */
    public int getDays() {
        return days;
    }


    /**
     * Sets the days value for this JP_ItemBreakdown.
     * 
     * @param days
     */
    public void setDays(int days) {
        this.days = days;
    }


    /**
     * Gets the paxType value for this JP_ItemBreakdown.
     * 
     * @return paxType
     */
    public java.lang.String getPaxType() {
        return paxType;
    }


    /**
     * Sets the paxType value for this JP_ItemBreakdown.
     * 
     * @param paxType
     */
    public void setPaxType(java.lang.String paxType) {
        this.paxType = paxType;
    }


    /**
     * Gets the ttaCode value for this JP_ItemBreakdown.
     * 
     * @return ttaCode
     */
    public int getTtaCode() {
        return ttaCode;
    }


    /**
     * Sets the ttaCode value for this JP_ItemBreakdown.
     * 
     * @param ttaCode
     */
    public void setTtaCode(int ttaCode) {
        this.ttaCode = ttaCode;
    }


    /**
     * Gets the supplierAmount value for this JP_ItemBreakdown.
     * 
     * @return supplierAmount
     */
    public double getSupplierAmount() {
        return supplierAmount;
    }


    /**
     * Sets the supplierAmount value for this JP_ItemBreakdown.
     * 
     * @param supplierAmount
     */
    public void setSupplierAmount(double supplierAmount) {
        this.supplierAmount = supplierAmount;
    }


    /**
     * Gets the supplierCurrency value for this JP_ItemBreakdown.
     * 
     * @return supplierCurrency
     */
    public java.lang.String getSupplierCurrency() {
        return supplierCurrency;
    }


    /**
     * Sets the supplierCurrency value for this JP_ItemBreakdown.
     * 
     * @param supplierCurrency
     */
    public void setSupplierCurrency(java.lang.String supplierCurrency) {
        this.supplierCurrency = supplierCurrency;
    }


    /**
     * Gets the source value for this JP_ItemBreakdown.
     * 
     * @return source
     */
    public java.lang.String getSource() {
        return source;
    }


    /**
     * Sets the source value for this JP_ItemBreakdown.
     * 
     * @param source
     */
    public void setSource(java.lang.String source) {
        this.source = source;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ItemBreakdown)) return false;
        JP_ItemBreakdown other = (JP_ItemBreakdown) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.amount == other.getAmount() &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            this.quantity == other.getQuantity() &&
            this.days == other.getDays() &&
            ((this.paxType==null && other.getPaxType()==null) || 
             (this.paxType!=null &&
              this.paxType.equals(other.getPaxType()))) &&
            this.ttaCode == other.getTtaCode() &&
            this.supplierAmount == other.getSupplierAmount() &&
            ((this.supplierCurrency==null && other.getSupplierCurrency()==null) || 
             (this.supplierCurrency!=null &&
              this.supplierCurrency.equals(other.getSupplierCurrency()))) &&
            ((this.source==null && other.getSource()==null) || 
             (this.source!=null &&
              this.source.equals(other.getSource())));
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
        _hashCode += new Double(getAmount()).hashCode();
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        _hashCode += getQuantity();
        _hashCode += getDays();
        if (getPaxType() != null) {
            _hashCode += getPaxType().hashCode();
        }
        _hashCode += getTtaCode();
        _hashCode += new Double(getSupplierAmount()).hashCode();
        if (getSupplierCurrency() != null) {
            _hashCode += getSupplierCurrency().hashCode();
        }
        if (getSource() != null) {
            _hashCode += getSource().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ItemBreakdown.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemBreakdown"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("amount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Amount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("date");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Date"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quantity");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Quantity"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("days");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Days"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paxType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaxType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ttaCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TtaCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("supplierAmount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SupplierAmount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("supplierCurrency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SupplierCurrency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("source");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Source"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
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
