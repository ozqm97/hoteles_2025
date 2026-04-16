/**
 * JP_PackageCalendarPriceParameter.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageCalendarPriceParameter  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackagesCodeList[] packageCodes;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private int originZone;  // attribute

    private int destinationZone;  // attribute

    public JP_PackageCalendarPriceParameter() {
    }

    public JP_PackageCalendarPriceParameter(
           es.juniper.www.webservice._2007.JP_PackagesCodeList[] packageCodes,
           java.util.Date start,
           java.util.Date end,
           int originZone,
           int destinationZone) {
           this.packageCodes = packageCodes;
           this.start = start;
           this.end = end;
           this.originZone = originZone;
           this.destinationZone = destinationZone;
    }


    /**
     * Gets the packageCodes value for this JP_PackageCalendarPriceParameter.
     * 
     * @return packageCodes
     */
    public es.juniper.www.webservice._2007.JP_PackagesCodeList[] getPackageCodes() {
        return packageCodes;
    }


    /**
     * Sets the packageCodes value for this JP_PackageCalendarPriceParameter.
     * 
     * @param packageCodes
     */
    public void setPackageCodes(es.juniper.www.webservice._2007.JP_PackagesCodeList[] packageCodes) {
        this.packageCodes = packageCodes;
    }


    /**
     * Gets the start value for this JP_PackageCalendarPriceParameter.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_PackageCalendarPriceParameter.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_PackageCalendarPriceParameter.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_PackageCalendarPriceParameter.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the originZone value for this JP_PackageCalendarPriceParameter.
     * 
     * @return originZone
     */
    public int getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_PackageCalendarPriceParameter.
     * 
     * @param originZone
     */
    public void setOriginZone(int originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the destinationZone value for this JP_PackageCalendarPriceParameter.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_PackageCalendarPriceParameter.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageCalendarPriceParameter)) return false;
        JP_PackageCalendarPriceParameter other = (JP_PackageCalendarPriceParameter) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageCodes==null && other.getPackageCodes()==null) || 
             (this.packageCodes!=null &&
              java.util.Arrays.equals(this.packageCodes, other.getPackageCodes()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.originZone == other.getOriginZone() &&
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
        if (getPackageCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackageCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackageCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += getOriginZone();
        _hashCode += getDestinationZone();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageCalendarPriceParameter.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceParameter"));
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
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackagesCodeList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Package"));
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
