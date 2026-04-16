/**
 * JP_ServiceAdditionalElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceAdditionalElement  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    private es.juniper.www.webservice._2007.JP_RelatedServiceInfo relatedServiceInfo;

    private int code;  // attribute

    public JP_ServiceAdditionalElement() {
    }

    public JP_ServiceAdditionalElement(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations,
           es.juniper.www.webservice._2007.JP_RelatedServiceInfo relatedServiceInfo,
           int code) {
           this.name = name;
           this.restrictedMeetingPoints = restrictedMeetingPoints;
           this.origins = origins;
           this.destinations = destinations;
           this.relatedServiceInfo = relatedServiceInfo;
           this.code = code;
    }


    /**
     * Gets the name value for this JP_ServiceAdditionalElement.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_ServiceAdditionalElement.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the restrictedMeetingPoints value for this JP_ServiceAdditionalElement.
     * 
     * @return restrictedMeetingPoints
     */
    public es.juniper.www.webservice._2007.JP_MeetingPoint[] getRestrictedMeetingPoints() {
        return restrictedMeetingPoints;
    }


    /**
     * Sets the restrictedMeetingPoints value for this JP_ServiceAdditionalElement.
     * 
     * @param restrictedMeetingPoints
     */
    public void setRestrictedMeetingPoints(es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints) {
        this.restrictedMeetingPoints = restrictedMeetingPoints;
    }


    /**
     * Gets the origins value for this JP_ServiceAdditionalElement.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_ServiceAdditionalElement.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_ServiceAdditionalElement.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_ServiceAdditionalElement.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the relatedServiceInfo value for this JP_ServiceAdditionalElement.
     * 
     * @return relatedServiceInfo
     */
    public es.juniper.www.webservice._2007.JP_RelatedServiceInfo getRelatedServiceInfo() {
        return relatedServiceInfo;
    }


    /**
     * Sets the relatedServiceInfo value for this JP_ServiceAdditionalElement.
     * 
     * @param relatedServiceInfo
     */
    public void setRelatedServiceInfo(es.juniper.www.webservice._2007.JP_RelatedServiceInfo relatedServiceInfo) {
        this.relatedServiceInfo = relatedServiceInfo;
    }


    /**
     * Gets the code value for this JP_ServiceAdditionalElement.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceAdditionalElement.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceAdditionalElement)) return false;
        JP_ServiceAdditionalElement other = (JP_ServiceAdditionalElement) obj;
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
            ((this.restrictedMeetingPoints==null && other.getRestrictedMeetingPoints()==null) || 
             (this.restrictedMeetingPoints!=null &&
              java.util.Arrays.equals(this.restrictedMeetingPoints, other.getRestrictedMeetingPoints()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.relatedServiceInfo==null && other.getRelatedServiceInfo()==null) || 
             (this.relatedServiceInfo!=null &&
              this.relatedServiceInfo.equals(other.getRelatedServiceInfo()))) &&
            this.code == other.getCode();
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
        if (getRestrictedMeetingPoints() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRestrictedMeetingPoints());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRestrictedMeetingPoints(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOrigins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOrigins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOrigins(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRelatedServiceInfo() != null) {
            _hashCode += getRelatedServiceInfo().hashCode();
        }
        _hashCode += getCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceAdditionalElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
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
        elemField.setFieldName("restrictedMeetingPoints");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedMeetingPoints"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPoint"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("origins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relatedServiceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelatedServiceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelatedServiceInfo"));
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
