/**
 * JP_HotelAdditionalElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelAdditionalElement  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_FreeNights freeNights;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_SupplementRelPaxDist[] supplementRelPaxesDist;

    private java.lang.String code;  // attribute

    private java.lang.String JPCode;  // attribute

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

    private int serviceDuration;  // attribute

    private java.lang.String roomCategory;  // attribute

    private java.util.Date paymentDate;  // attribute

    private double costValue;  // attribute

    private double percentatge;  // attribute

    private int firstDaySelected;  // attribute

    public JP_HotelAdditionalElement() {
    }

    public JP_HotelAdditionalElement(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_FreeNights freeNights,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_SupplementRelPaxDist[] supplementRelPaxesDist,
           java.lang.String code,
           java.lang.String JPCode,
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
           int serviceDuration,
           java.lang.String roomCategory,
           java.util.Date paymentDate,
           double costValue,
           double percentatge,
           int firstDaySelected) {
           this.name = name;
           this.description = description;
           this.freeNights = freeNights;
           this.prices = prices;
           this.supplementRelPaxesDist = supplementRelPaxesDist;
           this.code = code;
           this.JPCode = JPCode;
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
           this.serviceDuration = serviceDuration;
           this.roomCategory = roomCategory;
           this.paymentDate = paymentDate;
           this.costValue = costValue;
           this.percentatge = percentatge;
           this.firstDaySelected = firstDaySelected;
    }


    /**
     * Gets the name value for this JP_HotelAdditionalElement.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_HotelAdditionalElement.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_HotelAdditionalElement.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_HotelAdditionalElement.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the freeNights value for this JP_HotelAdditionalElement.
     * 
     * @return freeNights
     */
    public es.juniper.www.webservice._2007.JP_FreeNights getFreeNights() {
        return freeNights;
    }


    /**
     * Sets the freeNights value for this JP_HotelAdditionalElement.
     * 
     * @param freeNights
     */
    public void setFreeNights(es.juniper.www.webservice._2007.JP_FreeNights freeNights) {
        this.freeNights = freeNights;
    }


    /**
     * Gets the prices value for this JP_HotelAdditionalElement.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_HotelAdditionalElement.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the supplementRelPaxesDist value for this JP_HotelAdditionalElement.
     * 
     * @return supplementRelPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_SupplementRelPaxDist[] getSupplementRelPaxesDist() {
        return supplementRelPaxesDist;
    }


    /**
     * Sets the supplementRelPaxesDist value for this JP_HotelAdditionalElement.
     * 
     * @param supplementRelPaxesDist
     */
    public void setSupplementRelPaxesDist(es.juniper.www.webservice._2007.JP_SupplementRelPaxDist[] supplementRelPaxesDist) {
        this.supplementRelPaxesDist = supplementRelPaxesDist;
    }


    /**
     * Gets the code value for this JP_HotelAdditionalElement.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_HotelAdditionalElement.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JPCode value for this JP_HotelAdditionalElement.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JP_HotelAdditionalElement.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the _class value for this JP_HotelAdditionalElement.
     * 
     * @return _class
     */
    public java.lang.String get_class() {
        return _class;
    }


    /**
     * Sets the _class value for this JP_HotelAdditionalElement.
     * 
     * @param _class
     */
    public void set_class(java.lang.String _class) {
        this._class = _class;
    }


    /**
     * Gets the type value for this JP_HotelAdditionalElement.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_SupplementType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_HotelAdditionalElement.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_SupplementType type) {
        this.type = type;
    }


    /**
     * Gets the category value for this JP_HotelAdditionalElement.
     * 
     * @return category
     */
    public java.lang.String getCategory() {
        return category;
    }


    /**
     * Sets the category value for this JP_HotelAdditionalElement.
     * 
     * @param category
     */
    public void setCategory(java.lang.String category) {
        this.category = category;
    }


    /**
     * Gets the specialType value for this JP_HotelAdditionalElement.
     * 
     * @return specialType
     */
    public java.lang.String getSpecialType() {
        return specialType;
    }


    /**
     * Sets the specialType value for this JP_HotelAdditionalElement.
     * 
     * @param specialType
     */
    public void setSpecialType(java.lang.String specialType) {
        this.specialType = specialType;
    }


    /**
     * Gets the directPayment value for this JP_HotelAdditionalElement.
     * 
     * @return directPayment
     */
    public boolean isDirectPayment() {
        return directPayment;
    }


    /**
     * Sets the directPayment value for this JP_HotelAdditionalElement.
     * 
     * @param directPayment
     */
    public void setDirectPayment(boolean directPayment) {
        this.directPayment = directPayment;
    }


    /**
     * Gets the nonRefundable value for this JP_HotelAdditionalElement.
     * 
     * @return nonRefundable
     */
    public boolean isNonRefundable() {
        return nonRefundable;
    }


    /**
     * Sets the nonRefundable value for this JP_HotelAdditionalElement.
     * 
     * @param nonRefundable
     */
    public void setNonRefundable(boolean nonRefundable) {
        this.nonRefundable = nonRefundable;
    }


    /**
     * Gets the optional value for this JP_HotelAdditionalElement.
     * 
     * @return optional
     */
    public boolean isOptional() {
        return optional;
    }


    /**
     * Sets the optional value for this JP_HotelAdditionalElement.
     * 
     * @param optional
     */
    public void setOptional(boolean optional) {
        this.optional = optional;
    }


    /**
     * Gets the quantity value for this JP_HotelAdditionalElement.
     * 
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }


    /**
     * Sets the quantity value for this JP_HotelAdditionalElement.
     * 
     * @param quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    /**
     * Gets the begin value for this JP_HotelAdditionalElement.
     * 
     * @return begin
     */
    public java.util.Date getBegin() {
        return begin;
    }


    /**
     * Sets the begin value for this JP_HotelAdditionalElement.
     * 
     * @param begin
     */
    public void setBegin(java.util.Date begin) {
        this.begin = begin;
    }


    /**
     * Gets the end value for this JP_HotelAdditionalElement.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_HotelAdditionalElement.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the amount value for this JP_HotelAdditionalElement.
     * 
     * @return amount
     */
    public double getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this JP_HotelAdditionalElement.
     * 
     * @param amount
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }


    /**
     * Gets the currency value for this JP_HotelAdditionalElement.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JP_HotelAdditionalElement.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the ratePlanCode value for this JP_HotelAdditionalElement.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_HotelAdditionalElement.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the serviceDuration value for this JP_HotelAdditionalElement.
     * 
     * @return serviceDuration
     */
    public int getServiceDuration() {
        return serviceDuration;
    }


    /**
     * Sets the serviceDuration value for this JP_HotelAdditionalElement.
     * 
     * @param serviceDuration
     */
    public void setServiceDuration(int serviceDuration) {
        this.serviceDuration = serviceDuration;
    }


    /**
     * Gets the roomCategory value for this JP_HotelAdditionalElement.
     * 
     * @return roomCategory
     */
    public java.lang.String getRoomCategory() {
        return roomCategory;
    }


    /**
     * Sets the roomCategory value for this JP_HotelAdditionalElement.
     * 
     * @param roomCategory
     */
    public void setRoomCategory(java.lang.String roomCategory) {
        this.roomCategory = roomCategory;
    }


    /**
     * Gets the paymentDate value for this JP_HotelAdditionalElement.
     * 
     * @return paymentDate
     */
    public java.util.Date getPaymentDate() {
        return paymentDate;
    }


    /**
     * Sets the paymentDate value for this JP_HotelAdditionalElement.
     * 
     * @param paymentDate
     */
    public void setPaymentDate(java.util.Date paymentDate) {
        this.paymentDate = paymentDate;
    }


    /**
     * Gets the costValue value for this JP_HotelAdditionalElement.
     * 
     * @return costValue
     */
    public double getCostValue() {
        return costValue;
    }


    /**
     * Sets the costValue value for this JP_HotelAdditionalElement.
     * 
     * @param costValue
     */
    public void setCostValue(double costValue) {
        this.costValue = costValue;
    }


    /**
     * Gets the percentatge value for this JP_HotelAdditionalElement.
     * 
     * @return percentatge
     */
    public double getPercentatge() {
        return percentatge;
    }


    /**
     * Sets the percentatge value for this JP_HotelAdditionalElement.
     * 
     * @param percentatge
     */
    public void setPercentatge(double percentatge) {
        this.percentatge = percentatge;
    }


    /**
     * Gets the firstDaySelected value for this JP_HotelAdditionalElement.
     * 
     * @return firstDaySelected
     */
    public int getFirstDaySelected() {
        return firstDaySelected;
    }


    /**
     * Sets the firstDaySelected value for this JP_HotelAdditionalElement.
     * 
     * @param firstDaySelected
     */
    public void setFirstDaySelected(int firstDaySelected) {
        this.firstDaySelected = firstDaySelected;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelAdditionalElement)) return false;
        JP_HotelAdditionalElement other = (JP_HotelAdditionalElement) obj;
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
            ((this.freeNights==null && other.getFreeNights()==null) || 
             (this.freeNights!=null &&
              this.freeNights.equals(other.getFreeNights()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.supplementRelPaxesDist==null && other.getSupplementRelPaxesDist()==null) || 
             (this.supplementRelPaxesDist!=null &&
              java.util.Arrays.equals(this.supplementRelPaxesDist, other.getSupplementRelPaxesDist()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.JPCode==null && other.getJPCode()==null) || 
             (this.JPCode!=null &&
              this.JPCode.equals(other.getJPCode()))) &&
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
            this.serviceDuration == other.getServiceDuration() &&
            ((this.roomCategory==null && other.getRoomCategory()==null) || 
             (this.roomCategory!=null &&
              this.roomCategory.equals(other.getRoomCategory()))) &&
            ((this.paymentDate==null && other.getPaymentDate()==null) || 
             (this.paymentDate!=null &&
              this.paymentDate.equals(other.getPaymentDate()))) &&
            this.costValue == other.getCostValue() &&
            this.percentatge == other.getPercentatge() &&
            this.firstDaySelected == other.getFirstDaySelected();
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
        if (getFreeNights() != null) {
            _hashCode += getFreeNights().hashCode();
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
        if (getSupplementRelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplementRelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplementRelPaxesDist(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getJPCode() != null) {
            _hashCode += getJPCode().hashCode();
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
        _hashCode += getServiceDuration();
        if (getRoomCategory() != null) {
            _hashCode += getRoomCategory().hashCode();
        }
        if (getPaymentDate() != null) {
            _hashCode += getPaymentDate().hashCode();
        }
        _hashCode += new Double(getCostValue()).hashCode();
        _hashCode += new Double(getPercentatge()).hashCode();
        _hashCode += getFirstDaySelected();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelAdditionalElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPCode"));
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
        attrField.setFieldName("serviceDuration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ServiceDuration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomCategory");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomCategory"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("costValue");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CostValue"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("percentatge");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Percentatge"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("firstDaySelected");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FirstDaySelected"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("freeNights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FreeNights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FreeNights"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplementRelPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementRelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementRelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementRelPaxDist"));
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
