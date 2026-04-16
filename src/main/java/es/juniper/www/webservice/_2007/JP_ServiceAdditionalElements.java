/**
 * JP_ServiceAdditionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceAdditionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServiceAdditionalElement[] serviceSupplements;

    public JP_ServiceAdditionalElements() {
    }

    public JP_ServiceAdditionalElements(
           es.juniper.www.webservice._2007.JP_ServiceAdditionalElement[] serviceSupplements) {
           this.serviceSupplements = serviceSupplements;
    }


    /**
     * Gets the serviceSupplements value for this JP_ServiceAdditionalElements.
     * 
     * @return serviceSupplements
     */
    public es.juniper.www.webservice._2007.JP_ServiceAdditionalElement[] getServiceSupplements() {
        return serviceSupplements;
    }


    /**
     * Sets the serviceSupplements value for this JP_ServiceAdditionalElements.
     * 
     * @param serviceSupplements
     */
    public void setServiceSupplements(es.juniper.www.webservice._2007.JP_ServiceAdditionalElement[] serviceSupplements) {
        this.serviceSupplements = serviceSupplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceAdditionalElements)) return false;
        JP_ServiceAdditionalElements other = (JP_ServiceAdditionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serviceSupplements==null && other.getServiceSupplements()==null) || 
             (this.serviceSupplements!=null &&
              java.util.Arrays.equals(this.serviceSupplements, other.getServiceSupplements())));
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
        if (getServiceSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceSupplements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceAdditionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceSupplement"));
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
