/**
 * JP_OperationTime.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_OperationTime  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Hour[] hours;

    private es.juniper.www.webservice._2007.JP_OperationTimeDay day;  // attribute

    private java.util.Date dateFrom;  // attribute

    private java.util.Date dateTo;  // attribute

    public JP_OperationTime() {
    }

    public JP_OperationTime(
           es.juniper.www.webservice._2007.JP_Hour[] hours,
           es.juniper.www.webservice._2007.JP_OperationTimeDay day,
           java.util.Date dateFrom,
           java.util.Date dateTo) {
           this.hours = hours;
           this.day = day;
           this.dateFrom = dateFrom;
           this.dateTo = dateTo;
    }


    /**
     * Gets the hours value for this JP_OperationTime.
     * 
     * @return hours
     */
    public es.juniper.www.webservice._2007.JP_Hour[] getHours() {
        return hours;
    }


    /**
     * Sets the hours value for this JP_OperationTime.
     * 
     * @param hours
     */
    public void setHours(es.juniper.www.webservice._2007.JP_Hour[] hours) {
        this.hours = hours;
    }


    /**
     * Gets the day value for this JP_OperationTime.
     * 
     * @return day
     */
    public es.juniper.www.webservice._2007.JP_OperationTimeDay getDay() {
        return day;
    }


    /**
     * Sets the day value for this JP_OperationTime.
     * 
     * @param day
     */
    public void setDay(es.juniper.www.webservice._2007.JP_OperationTimeDay day) {
        this.day = day;
    }


    /**
     * Gets the dateFrom value for this JP_OperationTime.
     * 
     * @return dateFrom
     */
    public java.util.Date getDateFrom() {
        return dateFrom;
    }


    /**
     * Sets the dateFrom value for this JP_OperationTime.
     * 
     * @param dateFrom
     */
    public void setDateFrom(java.util.Date dateFrom) {
        this.dateFrom = dateFrom;
    }


    /**
     * Gets the dateTo value for this JP_OperationTime.
     * 
     * @return dateTo
     */
    public java.util.Date getDateTo() {
        return dateTo;
    }


    /**
     * Sets the dateTo value for this JP_OperationTime.
     * 
     * @param dateTo
     */
    public void setDateTo(java.util.Date dateTo) {
        this.dateTo = dateTo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_OperationTime)) return false;
        JP_OperationTime other = (JP_OperationTime) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hours==null && other.getHours()==null) || 
             (this.hours!=null &&
              java.util.Arrays.equals(this.hours, other.getHours()))) &&
            ((this.day==null && other.getDay()==null) || 
             (this.day!=null &&
              this.day.equals(other.getDay()))) &&
            ((this.dateFrom==null && other.getDateFrom()==null) || 
             (this.dateFrom!=null &&
              this.dateFrom.equals(other.getDateFrom()))) &&
            ((this.dateTo==null && other.getDateTo()==null) || 
             (this.dateTo!=null &&
              this.dateTo.equals(other.getDateTo())));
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
        if (getHours() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHours());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHours(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDay() != null) {
            _hashCode += getDay().hashCode();
        }
        if (getDateFrom() != null) {
            _hashCode += getDateFrom().hashCode();
        }
        if (getDateTo() != null) {
            _hashCode += getDateTo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_OperationTime.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationTime"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("day");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Day"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_OperationTime>Day"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dateFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DateFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dateTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DateTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hours");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hours"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Hour"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hour"));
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
