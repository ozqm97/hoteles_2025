/**
 * JP_PackageAdditionalElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageAdditionalElement  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private java.lang.String code;  // attribute

    private java.lang.String _class;  // attribute

    private es.juniper.www.webservice._2007.JP_SupplementType type;  // attribute

    private java.lang.String category;  // attribute

    private java.lang.String specialType;  // attribute

    private boolean directPayment;  // attribute

    private boolean nonRefundable;  // attribute

    private boolean optional;  // attribute

    private int quantity;  // attribute

    private java.util.Date begin;  // attribute

    private java.util.Date end;  // attribute

    private double amount;  // attribute

    private java.lang.String currency;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private int order;  // attribute

    private es.juniper.www.webservice._2007.JP_SupplementApplicationType applicationType;  // attribute

    public JP_PackageAdditionalElement() {
    }

    public JP_PackageAdditionalElement(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           java.lang.String code,
           java.lang.String _class,
           es.juniper.www.webservice._2007.JP_SupplementType type,
           java.lang.String category,
           java.lang.String specialType,
           boolean directPayment,
           boolean nonRefundable,
           boolean optional,
           int quantity,
           java.util.Date begin,
           java.util.Date end,
           double amount,
           java.lang.String currency,
           java.lang.String ratePlanCode,
           int order,
           es.juniper.www.webservice._2007.JP_SupplementApplicationType applicationType) {
           this.name = name;
           this.description = description;
           this.prices = prices;
           this.code = code;
           this._class = _class;
           this.type = type;
           this.category = category;
           this.specialType = specialType;
           this.directPayment = directPayment;
           this.nonRefundable = nonRefundable;
           this.optional = optional;
           this.quantity = quantity;
           this.begin = begin;
           this.end = end;
           this.amount = amount;
           this.currency = currency;
           this.ratePlanCode = ratePlanCode;
           this.order = order;
           this.applicationType = applicationType;
    }


    /**
     * Gets the name value for this JP_PackageAdditionalElement.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_PackageAdditionalElement.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_PackageAdditionalElement.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_PackageAdditionalElement.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the prices value for this JP_PackageAdditionalElement.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_PackageAdditionalElement.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the code value for this JP_PackageAdditionalElement.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_PackageAdditionalElement.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the _class value for this JP_PackageAdditionalElement.
     * 
     * @return _class
     */
    public java.lang.String get_class() {
        return _class;
    }


    /**
     * Sets the _class value for this JP_PackageAdditionalElement.
     * 
     * @param _class
     */
    public void set_class(java.lang.String _class) {
        this._class = _class;
    }


    /**
     * Gets the type value for this JP_PackageAdditionalElement.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_SupplementType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_PackageAdditionalElement.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_SupplementType type) {
        this.type = type;
    }


    /**
     * Gets the category value for this JP_PackageAdditionalElement.
     * 
     * @return category
     */
    public java.lang.String getCategory() {
        return category;
    }


    /**
     * Sets the category value for this JP_PackageAdditionalElement.
     * 
     * @param category
     */
    public void setCategory(java.lang.String category) {
        this.category = category;
    }


    /**
     * Gets the specialType value for this JP_PackageAdditionalElement.
     * 
     * @return specialType
     */
    public java.lang.String getSpecialType() {
        return specialType;
    }


    /**
     * Sets the specialType value for this JP_PackageAdditionalElement.
     * 
     * @param specialType
     */
    public void setSpecialType(java.lang.String specialType) {
        this.specialType = specialType;
    }


    /**
     * Gets the directPayment value for this JP_PackageAdditionalElement.
     * 
     * @return directPayment
     */
    public boolean isDirectPayment() {
        return directPayment;
    }


    /**
     * Sets the directPayment value for this JP_PackageAdditionalElement.
     * 
     * @param directPayment
     */
    public void setDirectPayment(boolean directPayment) {
        this.directPayment = directPayment;
    }


    /**
     * Gets the nonRefundable value for this JP_PackageAdditionalElement.
     * 
     * @return nonRefundable
     */
    public boolean isNonRefundable() {
        return nonRefundable;
    }


    /**
     * Sets the nonRefundable value for this JP_PackageAdditionalElement.
     * 
     * @param nonRefundable
     */
    public void setNonRefundable(boolean nonRefundable) {
        this.nonRefundable = nonRefundable;
    }


    /**
     * Gets the optional value for this JP_PackageAdditionalElement.
     * 
     * @return optional
     */
    public boolean isOptional() {
        return optional;
    }


    /**
     * Sets the optional value for this JP_PackageAdditionalElement.
     * 
     * @param optional
     */
    public void setOptional(boolean optional) {
        this.optional = optional;
    }


    /**
     * Gets the quantity value for this JP_PackageAdditionalElement.
     * 
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }


    /**
     * Sets the quantity value for this JP_PackageAdditionalElement.
     * 
     * @param quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    /**
     * Gets the begin value for this JP_PackageAdditionalElement.
     * 
     * @return begin
     */
    public java.util.Date getBegin() {
        return begin;
    }


    /**
     * Sets the begin value for this JP_PackageAdditionalElement.
     * 
     * @param begin
     */
    public void setBegin(java.util.Date begin) {
        this.begin = begin;
    }


    /**
     * Gets the end value for this JP_PackageAdditionalElement.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_PackageAdditionalElement.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the amount value for this JP_PackageAdditionalElement.
     * 
     * @return amount
     */
    public double getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this JP_PackageAdditionalElement.
     * 
     * @param amount
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }


    /**
     * Gets the currency value for this JP_PackageAdditionalElement.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JP_PackageAdditionalElement.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the ratePlanCode value for this JP_PackageAdditionalElement.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_PackageAdditionalElement.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the order value for this JP_PackageAdditionalElement.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_PackageAdditionalElement.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the applicationType value for this JP_PackageAdditionalElement.
     * 
     * @return applicationType
     */
    public es.juniper.www.webservice._2007.JP_SupplementApplicationType getApplicationType() {
        return applicationType;
    }


    /**
     * Sets the applicationType value for this JP_PackageAdditionalElement.
     * 
     * @param applicationType
     */
    public void setApplicationType(es.juniper.www.webservice._2007.JP_SupplementApplicationType applicationType) {
        this.applicationType = applicationType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageAdditionalElement)) return false;
        JP_PackageAdditionalElement other = (JP_PackageAdditionalElement) obj;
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
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this._class==null && other.get_class()==null) || 
             (this._class!=null &&
              this._class.equals(other.get_class()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.specialType==null && other.getSpecialType()==null) || 
             (this.specialType!=null &&
              this.specialType.equals(other.getSpecialType()))) &&
            this.directPayment == other.isDirectPayment() &&
            this.nonRefundable == other.isNonRefundable() &&
            this.optional == other.isOptional() &&
            this.quantity == other.getQuantity() &&
            ((this.begin==null && other.getBegin()==null) || 
             (this.begin!=null &&
              this.begin.equals(other.getBegin()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.amount == other.getAmount() &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            this.order == other.getOrder() &&
            ((this.applicationType==null && other.getApplicationType()==null) || 
             (this.applicationType!=null &&
              this.applicationType.equals(other.getApplicationType())));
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
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (get_class() != null) {
            _hashCode += get_class().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        if (getSpecialType() != null) {
            _hashCode += getSpecialType().hashCode();
        }
        _hashCode += (isDirectPayment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isNonRefundable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isOptional() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getQuantity();
        if (getBegin() != null) {
            _hashCode += getBegin().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += new Double(getAmount()).hashCode();
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        _hashCode += getOrder();
        if (getApplicationType() != null) {
            _hashCode += getApplicationType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageAdditionalElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("_class");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Class"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("category");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Category"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("specialType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SpecialType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("directPayment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DirectPayment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nonRefundable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NonRefundable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("optional");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Optional"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quantity");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Quantity"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("begin");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Begin"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("amount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Amount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Currency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applicationType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplicationType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementApplicationType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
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
