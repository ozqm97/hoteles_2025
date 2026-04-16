/**
 * JP_SearchSegmentBase.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JP_SearchSegmentBase  implements java.io.Serializable {
    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private Integer originZone;  // attribute

    private java.lang.String JPDCode;  // attribute

    private Integer destinationZone;  // attribute

    public JP_SearchSegmentBase() {
    }

    public JP_SearchSegmentBase(
           java.util.Date start,
           java.util.Date end,
           Integer originZone,
           java.lang.String JPDCode,
           Integer destinationZone) {
           this.start = start;
           this.end = end;
           this.originZone = originZone;
           this.JPDCode = JPDCode;
           this.destinationZone = destinationZone;
    }


    /**
     * Gets the start value for this JP_SearchSegmentBase.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_SearchSegmentBase.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_SearchSegmentBase.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_SearchSegmentBase.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the originZone value for this JP_SearchSegmentBase.
     * 
     * @return originZone
     */
    public Integer getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_SearchSegmentBase.
     * 
     * @param originZone
     */
    public void setOriginZone(Integer originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the JPDCode value for this JP_SearchSegmentBase.
     * 
     * @return JPDCode
     */
    public java.lang.String getJPDCode() {
        return JPDCode;
    }


    /**
     * Sets the JPDCode value for this JP_SearchSegmentBase.
     * 
     * @param JPDCode
     */
    public void setJPDCode(java.lang.String JPDCode) {
        this.JPDCode = JPDCode;
    }


    /**
     * Gets the destinationZone value for this JP_SearchSegmentBase.
     * 
     * @return destinationZone
     */
    public Integer getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_SearchSegmentBase.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(Integer destinationZone) {
        this.destinationZone = destinationZone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentBase)) return false;
        JP_SearchSegmentBase other = (JP_SearchSegmentBase) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.originZone == other.getOriginZone() &&
            ((this.JPDCode==null && other.getJPDCode()==null) || 
             (this.JPDCode!=null &&
              this.JPDCode.equals(other.getJPDCode()))) &&
            this.destinationZone == other.getDestinationZone();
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
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += getOriginZone();
        if (getJPDCode() != null) {
            _hashCode += getJPDCode().hashCode();
        }
        _hashCode += getDestinationZone();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentBase.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentBase"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPDCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
