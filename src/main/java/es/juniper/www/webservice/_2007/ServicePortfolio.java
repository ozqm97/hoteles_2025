/**
 * ServicePortfolio.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class ServicePortfolio  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServicePortfolioRQ servicePortfolioRQ;

    public ServicePortfolio() {
    }

    public ServicePortfolio(
           es.juniper.www.webservice._2007.JP_ServicePortfolioRQ servicePortfolioRQ) {
           this.servicePortfolioRQ = servicePortfolioRQ;
    }


    /**
     * Gets the servicePortfolioRQ value for this ServicePortfolio.
     * 
     * @return servicePortfolioRQ
     */
    public es.juniper.www.webservice._2007.JP_ServicePortfolioRQ getServicePortfolioRQ() {
        return servicePortfolioRQ;
    }


    /**
     * Sets the servicePortfolioRQ value for this ServicePortfolio.
     * 
     * @param servicePortfolioRQ
     */
    public void setServicePortfolioRQ(es.juniper.www.webservice._2007.JP_ServicePortfolioRQ servicePortfolioRQ) {
        this.servicePortfolioRQ = servicePortfolioRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ServicePortfolio)) return false;
        ServicePortfolio other = (ServicePortfolio) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.servicePortfolioRQ==null && other.getServicePortfolioRQ()==null) || 
             (this.servicePortfolioRQ!=null &&
              this.servicePortfolioRQ.equals(other.getServicePortfolioRQ())));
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
        if (getServicePortfolioRQ() != null) {
            _hashCode += getServicePortfolioRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ServicePortfolio.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServicePortfolio"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePortfolioRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServicePortfolioRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicePortfolioRQ"));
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
