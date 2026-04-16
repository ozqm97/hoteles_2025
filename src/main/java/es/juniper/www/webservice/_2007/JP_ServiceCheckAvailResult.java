/**
 * JP_ServiceCheckAvailResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceCheckAvailResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo;

    private es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private int destinationZone;  // attribute

    private java.lang.String code;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    public JP_ServiceCheckAvailResult() {
    }

    public JP_ServiceCheckAvailResult(
           es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo,
           es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions,
           java.util.Date start,
           java.util.Date end,
           int destinationZone,
           java.lang.String code,
           es.juniper.www.webservice._2007.JP_AvailStatus status) {
           this.serviceInfo = serviceInfo;
           this.serviceOptions = serviceOptions;
           this.start = start;
           this.end = end;
           this.destinationZone = destinationZone;
           this.code = code;
           this.status = status;
    }


    /**
     * Gets the serviceInfo value for this JP_ServiceCheckAvailResult.
     * 
     * @return serviceInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceInfo getServiceInfo() {
        return serviceInfo;
    }


    /**
     * Sets the serviceInfo value for this JP_ServiceCheckAvailResult.
     * 
     * @param serviceInfo
     */
    public void setServiceInfo(es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }


    /**
     * Gets the serviceOptions value for this JP_ServiceCheckAvailResult.
     * 
     * @return serviceOptions
     */
    public es.juniper.www.webservice._2007.JP_ServiceOption[] getServiceOptions() {
        return serviceOptions;
    }


    /**
     * Sets the serviceOptions value for this JP_ServiceCheckAvailResult.
     * 
     * @param serviceOptions
     */
    public void setServiceOptions(es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions) {
        this.serviceOptions = serviceOptions;
    }


    /**
     * Gets the start value for this JP_ServiceCheckAvailResult.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_ServiceCheckAvailResult.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_ServiceCheckAvailResult.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_ServiceCheckAvailResult.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the destinationZone value for this JP_ServiceCheckAvailResult.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_ServiceCheckAvailResult.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the code value for this JP_ServiceCheckAvailResult.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceCheckAvailResult.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the status value for this JP_ServiceCheckAvailResult.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_ServiceCheckAvailResult.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceCheckAvailResult)) return false;
        JP_ServiceCheckAvailResult other = (JP_ServiceCheckAvailResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serviceInfo==null && other.getServiceInfo()==null) || 
             (this.serviceInfo!=null &&
              this.serviceInfo.equals(other.getServiceInfo()))) &&
            ((this.serviceOptions==null && other.getServiceOptions()==null) || 
             (this.serviceOptions!=null &&
              java.util.Arrays.equals(this.serviceOptions, other.getServiceOptions()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.destinationZone == other.getDestinationZone() &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus())));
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
        if (getServiceInfo() != null) {
            _hashCode += getServiceInfo().hashCode();
        }
        if (getServiceOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceOptions(), i);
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
        _hashCode += getDestinationZone();
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceCheckAvailResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCheckAvailResult"));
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
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOption"));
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
