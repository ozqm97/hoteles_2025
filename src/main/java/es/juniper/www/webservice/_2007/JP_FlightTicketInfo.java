/**
 * JP_FlightTicketInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightTicketInfo  implements java.io.Serializable {
    private java.lang.String status;

    private es.juniper.www.webservice._2007.JP_Pax[] paxes;

    private java.lang.String locator;  // attribute

    public JP_FlightTicketInfo() {
    }

    public JP_FlightTicketInfo(
           java.lang.String status,
           es.juniper.www.webservice._2007.JP_Pax[] paxes,
           java.lang.String locator) {
           this.status = status;
           this.paxes = paxes;
           this.locator = locator;
    }


    /**
     * Gets the status value for this JP_FlightTicketInfo.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_FlightTicketInfo.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }


    /**
     * Gets the paxes value for this JP_FlightTicketInfo.
     * 
     * @return paxes
     */
    public es.juniper.www.webservice._2007.JP_Pax[] getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this JP_FlightTicketInfo.
     * 
     * @param paxes
     */
    public void setPaxes(es.juniper.www.webservice._2007.JP_Pax[] paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the locator value for this JP_FlightTicketInfo.
     * 
     * @return locator
     */
    public java.lang.String getLocator() {
        return locator;
    }


    /**
     * Sets the locator value for this JP_FlightTicketInfo.
     * 
     * @param locator
     */
    public void setLocator(java.lang.String locator) {
        this.locator = locator;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightTicketInfo)) return false;
        JP_FlightTicketInfo other = (JP_FlightTicketInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              java.util.Arrays.equals(this.paxes, other.getPaxes()))) &&
            ((this.locator==null && other.getLocator()==null) || 
             (this.locator!=null &&
              this.locator.equals(other.getLocator())));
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
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getLocator() != null) {
            _hashCode += getLocator().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightTicketInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("locator");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Locator"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Paxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Pax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Pax"));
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
