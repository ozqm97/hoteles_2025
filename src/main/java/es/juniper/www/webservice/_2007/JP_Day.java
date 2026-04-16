/**
 * JP_Day.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Day  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Harbor harbor;

    private java.lang.String code;  // attribute

    private org.apache.axis.types.Time departureTime;  // attribute

    private org.apache.axis.types.Time arrivalTime;  // attribute

    private int order;  // attribute

    private boolean onSea;  // attribute

    public JP_Day() {
    }

    public JP_Day(
           es.juniper.www.webservice._2007.JP_Harbor harbor,
           java.lang.String code,
           org.apache.axis.types.Time departureTime,
           org.apache.axis.types.Time arrivalTime,
           int order,
           boolean onSea) {
           this.harbor = harbor;
           this.code = code;
           this.departureTime = departureTime;
           this.arrivalTime = arrivalTime;
           this.order = order;
           this.onSea = onSea;
    }


    /**
     * Gets the harbor value for this JP_Day.
     * 
     * @return harbor
     */
    public es.juniper.www.webservice._2007.JP_Harbor getHarbor() {
        return harbor;
    }


    /**
     * Sets the harbor value for this JP_Day.
     * 
     * @param harbor
     */
    public void setHarbor(es.juniper.www.webservice._2007.JP_Harbor harbor) {
        this.harbor = harbor;
    }


    /**
     * Gets the code value for this JP_Day.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Day.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the departureTime value for this JP_Day.
     * 
     * @return departureTime
     */
    public org.apache.axis.types.Time getDepartureTime() {
        return departureTime;
    }


    /**
     * Sets the departureTime value for this JP_Day.
     * 
     * @param departureTime
     */
    public void setDepartureTime(org.apache.axis.types.Time departureTime) {
        this.departureTime = departureTime;
    }


    /**
     * Gets the arrivalTime value for this JP_Day.
     * 
     * @return arrivalTime
     */
    public org.apache.axis.types.Time getArrivalTime() {
        return arrivalTime;
    }


    /**
     * Sets the arrivalTime value for this JP_Day.
     * 
     * @param arrivalTime
     */
    public void setArrivalTime(org.apache.axis.types.Time arrivalTime) {
        this.arrivalTime = arrivalTime;
    }


    /**
     * Gets the order value for this JP_Day.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_Day.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the onSea value for this JP_Day.
     * 
     * @return onSea
     */
    public boolean isOnSea() {
        return onSea;
    }


    /**
     * Sets the onSea value for this JP_Day.
     * 
     * @param onSea
     */
    public void setOnSea(boolean onSea) {
        this.onSea = onSea;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Day)) return false;
        JP_Day other = (JP_Day) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.harbor==null && other.getHarbor()==null) || 
             (this.harbor!=null &&
              this.harbor.equals(other.getHarbor()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.departureTime==null && other.getDepartureTime()==null) || 
             (this.departureTime!=null &&
              this.departureTime.equals(other.getDepartureTime()))) &&
            ((this.arrivalTime==null && other.getArrivalTime()==null) || 
             (this.arrivalTime!=null &&
              this.arrivalTime.equals(other.getArrivalTime()))) &&
            this.order == other.getOrder() &&
            this.onSea == other.isOnSea();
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
        if (getHarbor() != null) {
            _hashCode += getHarbor().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getDepartureTime() != null) {
            _hashCode += getDepartureTime().hashCode();
        }
        if (getArrivalTime() != null) {
            _hashCode += getArrivalTime().hashCode();
        }
        _hashCode += getOrder();
        _hashCode += (isOnSea() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Day.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Day"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureTime");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureTime"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalTime");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalTime"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("onSea");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OnSea"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("harbor");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Harbor"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Harbor"));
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
