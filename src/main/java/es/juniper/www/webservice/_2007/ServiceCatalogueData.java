/**
 * ServiceCatalogueData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class ServiceCatalogueData  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ serviceCatalogueDataRQ;

    public ServiceCatalogueData() {
    }

    public ServiceCatalogueData(
           es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ serviceCatalogueDataRQ) {
           this.serviceCatalogueDataRQ = serviceCatalogueDataRQ;
    }


    /**
     * Gets the serviceCatalogueDataRQ value for this ServiceCatalogueData.
     * 
     * @return serviceCatalogueDataRQ
     */
    public es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ getServiceCatalogueDataRQ() {
        return serviceCatalogueDataRQ;
    }


    /**
     * Sets the serviceCatalogueDataRQ value for this ServiceCatalogueData.
     * 
     * @param serviceCatalogueDataRQ
     */
    public void setServiceCatalogueDataRQ(es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ serviceCatalogueDataRQ) {
        this.serviceCatalogueDataRQ = serviceCatalogueDataRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ServiceCatalogueData)) return false;
        ServiceCatalogueData other = (ServiceCatalogueData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serviceCatalogueDataRQ==null && other.getServiceCatalogueDataRQ()==null) || 
             (this.serviceCatalogueDataRQ!=null &&
              this.serviceCatalogueDataRQ.equals(other.getServiceCatalogueDataRQ())));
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
        if (getServiceCatalogueDataRQ() != null) {
            _hashCode += getServiceCatalogueDataRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ServiceCatalogueData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceCatalogueData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceCatalogueDataRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceCatalogueDataRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCatalogueDataRQ"));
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
