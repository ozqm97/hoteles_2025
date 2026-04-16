/**
 * JP_Rule.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Rule  implements java.io.Serializable {
    private int from;  // attribute

    private int to;  // attribute

    private java.util.Date dateFrom;  // attribute

    private java.lang.String dateFromHour;  // attribute

    private java.util.Date dateTo;  // attribute

    private java.lang.String dateToHour;  // attribute

    private es.juniper.www.webservice._2007.JP_RuleType type;  // attribute

    private double fixedPrice;  // attribute

    private double percentPrice;  // attribute

    private double firstNightPrice;  // attribute

    private double mostExpensiveNightPrice;  // attribute

    private int nights;  // attribute

    private int stayLengthFrom;  // attribute

    private int stayLengthTo;  // attribute

    private es.juniper.www.webservice._2007.JP_RuleApplicationTypeNights applicationTypeNights;  // attribute

    public JP_Rule() {
    }

    public JP_Rule(
           int from,
           int to,
           java.util.Date dateFrom,
           java.lang.String dateFromHour,
           java.util.Date dateTo,
           java.lang.String dateToHour,
           es.juniper.www.webservice._2007.JP_RuleType type,
           double fixedPrice,
           double percentPrice,
           double firstNightPrice,
           double mostExpensiveNightPrice,
           int nights,
           int stayLengthFrom,
           int stayLengthTo,
           es.juniper.www.webservice._2007.JP_RuleApplicationTypeNights applicationTypeNights) {
           this.from = from;
           this.to = to;
           this.dateFrom = dateFrom;
           this.dateFromHour = dateFromHour;
           this.dateTo = dateTo;
           this.dateToHour = dateToHour;
           this.type = type;
           this.fixedPrice = fixedPrice;
           this.percentPrice = percentPrice;
           this.firstNightPrice = firstNightPrice;
           this.mostExpensiveNightPrice = mostExpensiveNightPrice;
           this.nights = nights;
           this.stayLengthFrom = stayLengthFrom;
           this.stayLengthTo = stayLengthTo;
           this.applicationTypeNights = applicationTypeNights;
    }


    /**
     * Gets the from value for this JP_Rule.
     * 
     * @return from
     */
    public int getFrom() {
        return from;
    }


    /**
     * Sets the from value for this JP_Rule.
     * 
     * @param from
     */
    public void setFrom(int from) {
        this.from = from;
    }


    /**
     * Gets the to value for this JP_Rule.
     * 
     * @return to
     */
    public int getTo() {
        return to;
    }


    /**
     * Sets the to value for this JP_Rule.
     * 
     * @param to
     */
    public void setTo(int to) {
        this.to = to;
    }


    /**
     * Gets the dateFrom value for this JP_Rule.
     * 
     * @return dateFrom
     */
    public java.util.Date getDateFrom() {
        return dateFrom;
    }


    /**
     * Sets the dateFrom value for this JP_Rule.
     * 
     * @param dateFrom
     */
    public void setDateFrom(java.util.Date dateFrom) {
        this.dateFrom = dateFrom;
    }


    /**
     * Gets the dateFromHour value for this JP_Rule.
     * 
     * @return dateFromHour
     */
    public java.lang.String getDateFromHour() {
        return dateFromHour;
    }


    /**
     * Sets the dateFromHour value for this JP_Rule.
     * 
     * @param dateFromHour
     */
    public void setDateFromHour(java.lang.String dateFromHour) {
        this.dateFromHour = dateFromHour;
    }


    /**
     * Gets the dateTo value for this JP_Rule.
     * 
     * @return dateTo
     */
    public java.util.Date getDateTo() {
        return dateTo;
    }


    /**
     * Sets the dateTo value for this JP_Rule.
     * 
     * @param dateTo
     */
    public void setDateTo(java.util.Date dateTo) {
        this.dateTo = dateTo;
    }


    /**
     * Gets the dateToHour value for this JP_Rule.
     * 
     * @return dateToHour
     */
    public java.lang.String getDateToHour() {
        return dateToHour;
    }


    /**
     * Sets the dateToHour value for this JP_Rule.
     * 
     * @param dateToHour
     */
    public void setDateToHour(java.lang.String dateToHour) {
        this.dateToHour = dateToHour;
    }


    /**
     * Gets the type value for this JP_Rule.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_RuleType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_Rule.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_RuleType type) {
        this.type = type;
    }


    /**
     * Gets the fixedPrice value for this JP_Rule.
     * 
     * @return fixedPrice
     */
    public double getFixedPrice() {
        return fixedPrice;
    }


    /**
     * Sets the fixedPrice value for this JP_Rule.
     * 
     * @param fixedPrice
     */
    public void setFixedPrice(double fixedPrice) {
        this.fixedPrice = fixedPrice;
    }


    /**
     * Gets the percentPrice value for this JP_Rule.
     * 
     * @return percentPrice
     */
    public double getPercentPrice() {
        return percentPrice;
    }


    /**
     * Sets the percentPrice value for this JP_Rule.
     * 
     * @param percentPrice
     */
    public void setPercentPrice(double percentPrice) {
        this.percentPrice = percentPrice;
    }


    /**
     * Gets the firstNightPrice value for this JP_Rule.
     * 
     * @return firstNightPrice
     */
    public double getFirstNightPrice() {
        return firstNightPrice;
    }


    /**
     * Sets the firstNightPrice value for this JP_Rule.
     * 
     * @param firstNightPrice
     */
    public void setFirstNightPrice(double firstNightPrice) {
        this.firstNightPrice = firstNightPrice;
    }


    /**
     * Gets the mostExpensiveNightPrice value for this JP_Rule.
     * 
     * @return mostExpensiveNightPrice
     */
    public double getMostExpensiveNightPrice() {
        return mostExpensiveNightPrice;
    }


    /**
     * Sets the mostExpensiveNightPrice value for this JP_Rule.
     * 
     * @param mostExpensiveNightPrice
     */
    public void setMostExpensiveNightPrice(double mostExpensiveNightPrice) {
        this.mostExpensiveNightPrice = mostExpensiveNightPrice;
    }


    /**
     * Gets the nights value for this JP_Rule.
     * 
     * @return nights
     */
    public int getNights() {
        return nights;
    }


    /**
     * Sets the nights value for this JP_Rule.
     * 
     * @param nights
     */
    public void setNights(int nights) {
        this.nights = nights;
    }


    /**
     * Gets the stayLengthFrom value for this JP_Rule.
     * 
     * @return stayLengthFrom
     */
    public int getStayLengthFrom() {
        return stayLengthFrom;
    }


    /**
     * Sets the stayLengthFrom value for this JP_Rule.
     * 
     * @param stayLengthFrom
     */
    public void setStayLengthFrom(int stayLengthFrom) {
        this.stayLengthFrom = stayLengthFrom;
    }


    /**
     * Gets the stayLengthTo value for this JP_Rule.
     * 
     * @return stayLengthTo
     */
    public int getStayLengthTo() {
        return stayLengthTo;
    }


    /**
     * Sets the stayLengthTo value for this JP_Rule.
     * 
     * @param stayLengthTo
     */
    public void setStayLengthTo(int stayLengthTo) {
        this.stayLengthTo = stayLengthTo;
    }


    /**
     * Gets the applicationTypeNights value for this JP_Rule.
     * 
     * @return applicationTypeNights
     */
    public es.juniper.www.webservice._2007.JP_RuleApplicationTypeNights getApplicationTypeNights() {
        return applicationTypeNights;
    }


    /**
     * Sets the applicationTypeNights value for this JP_Rule.
     * 
     * @param applicationTypeNights
     */
    public void setApplicationTypeNights(es.juniper.www.webservice._2007.JP_RuleApplicationTypeNights applicationTypeNights) {
        this.applicationTypeNights = applicationTypeNights;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Rule)) return false;
        JP_Rule other = (JP_Rule) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.from == other.getFrom() &&
            this.to == other.getTo() &&
            ((this.dateFrom==null && other.getDateFrom()==null) || 
             (this.dateFrom!=null &&
              this.dateFrom.equals(other.getDateFrom()))) &&
            ((this.dateFromHour==null && other.getDateFromHour()==null) || 
             (this.dateFromHour!=null &&
              this.dateFromHour.equals(other.getDateFromHour()))) &&
            ((this.dateTo==null && other.getDateTo()==null) || 
             (this.dateTo!=null &&
              this.dateTo.equals(other.getDateTo()))) &&
            ((this.dateToHour==null && other.getDateToHour()==null) || 
             (this.dateToHour!=null &&
              this.dateToHour.equals(other.getDateToHour()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.fixedPrice == other.getFixedPrice() &&
            this.percentPrice == other.getPercentPrice() &&
            this.firstNightPrice == other.getFirstNightPrice() &&
            this.mostExpensiveNightPrice == other.getMostExpensiveNightPrice() &&
            this.nights == other.getNights() &&
            this.stayLengthFrom == other.getStayLengthFrom() &&
            this.stayLengthTo == other.getStayLengthTo() &&
            ((this.applicationTypeNights==null && other.getApplicationTypeNights()==null) || 
             (this.applicationTypeNights!=null &&
              this.applicationTypeNights.equals(other.getApplicationTypeNights())));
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
        _hashCode += getFrom();
        _hashCode += getTo();
        if (getDateFrom() != null) {
            _hashCode += getDateFrom().hashCode();
        }
        if (getDateFromHour() != null) {
            _hashCode += getDateFromHour().hashCode();
        }
        if (getDateTo() != null) {
            _hashCode += getDateTo().hashCode();
        }
        if (getDateToHour() != null) {
            _hashCode += getDateToHour().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += new Double(getFixedPrice()).hashCode();
        _hashCode += new Double(getPercentPrice()).hashCode();
        _hashCode += new Double(getFirstNightPrice()).hashCode();
        _hashCode += new Double(getMostExpensiveNightPrice()).hashCode();
        _hashCode += getNights();
        _hashCode += getStayLengthFrom();
        _hashCode += getStayLengthTo();
        if (getApplicationTypeNights() != null) {
            _hashCode += getApplicationTypeNights().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Rule.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Rule"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("from");
        attrField.setXmlName(new javax.xml.namespace.QName("", "From"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("to");
        attrField.setXmlName(new javax.xml.namespace.QName("", "To"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dateFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DateFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dateFromHour");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DateFromHour"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dateTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DateTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dateToHour");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DateToHour"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Rule>Type"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fixedPrice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FixedPrice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("percentPrice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PercentPrice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("firstNightPrice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FirstNightPrice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("mostExpensiveNightPrice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MostExpensiveNightPrice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Nights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("stayLengthFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StayLengthFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("stayLengthTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StayLengthTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applicationTypeNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplicationTypeNights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Rule>ApplicationTypeNights"));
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
