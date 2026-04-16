/**
 * JP_RouteDispo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RouteDispo  implements java.io.Serializable {
    private int origin;  // attribute

    private int destination;  // attribute

    private java.lang.String originIATA;  // attribute

    private java.lang.String destinationIATA;  // attribute

    private java.util.Date date;  // attribute

    public JP_RouteDispo() {
    }

    public JP_RouteDispo(
           int origin,
           int destination,
           java.lang.String originIATA,
           java.lang.String destinationIATA,
           java.util.Date date) {
           this.origin = origin;
           this.destination = destination;
           this.originIATA = originIATA;
           this.destinationIATA = destinationIATA;
           this.date = date;
    }


    /**
     * Gets the origin value for this JP_RouteDispo.
     * 
     * @return origin
     */
    public int getOrigin() {
        return origin;
    }


    /**
     * Sets the origin value for this JP_RouteDispo.
     * 
     * @param origin
     */
    public void setOrigin(int origin) {
        this.origin = origin;
    }


    /**
     * Gets the destination value for this JP_RouteDispo.
     * 
     * @return destination
     */
    public int getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this JP_RouteDispo.
     * 
     * @param destination
     */
    public void setDestination(int destination) {
        this.destination = destination;
    }


    /**
     * Gets the originIATA value for this JP_RouteDispo.
     * 
     * @return originIATA
     */
    public java.lang.String getOriginIATA() {
        return originIATA;
    }


    /**
     * Sets the originIATA value for this JP_RouteDispo.
     * 
     * @param originIATA
     */
    public void setOriginIATA(java.lang.String originIATA) {
        this.originIATA = originIATA;
    }


    /**
     * Gets the destinationIATA value for this JP_RouteDispo.
     * 
     * @return destinationIATA
     */
    public java.lang.String getDestinationIATA() {
        return destinationIATA;
    }


    /**
     * Sets the destinationIATA value for this JP_RouteDispo.
     * 
     * @param destinationIATA
     */
    public void setDestinationIATA(java.lang.String destinationIATA) {
        this.destinationIATA = destinationIATA;
    }


    /**
     * Gets the date value for this JP_RouteDispo.
     * 
     * @return date
     */
    public java.util.Date getDate() {
        return date;
    }


    /**
     * Sets the date value for this JP_RouteDispo.
     * 
     * @param date
     */
    public void setDate(java.util.Date date) {
        this.date = date;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RouteDispo)) return false;
        JP_RouteDispo other = (JP_RouteDispo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.origin == other.getOrigin() &&
            this.destination == other.getDestination() &&
            ((this.originIATA==null && other.getOriginIATA()==null) || 
             (this.originIATA!=null &&
              this.originIATA.equals(other.getOriginIATA()))) &&
            ((this.destinationIATA==null && other.getDestinationIATA()==null) || 
             (this.destinationIATA!=null &&
              this.destinationIATA.equals(other.getDestinationIATA()))) &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate())));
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
        _hashCode += getOrigin();
        _hashCode += getDestination();
        if (getOriginIATA() != null) {
            _hashCode += getOriginIATA().hashCode();
        }
        if (getDestinationIATA() != null) {
            _hashCode += getDestinationIATA().hashCode();
        }
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RouteDispo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteDispo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("origin");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Origin"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Destination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originIATA");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginIATA"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationIATA");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationIATA"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("date");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Date"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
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
