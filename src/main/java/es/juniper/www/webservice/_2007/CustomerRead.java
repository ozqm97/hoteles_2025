/**
 * CustomerRead.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class CustomerRead  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CustomerRead customerReadRQ;

    public CustomerRead() {
    }

    public CustomerRead(
           es.juniper.www.webservice._2007.JP_CustomerRead customerReadRQ) {
           this.customerReadRQ = customerReadRQ;
    }


    /**
     * Gets the customerReadRQ value for this CustomerRead.
     * 
     * @return customerReadRQ
     */
    public es.juniper.www.webservice._2007.JP_CustomerRead getCustomerReadRQ() {
        return customerReadRQ;
    }


    /**
     * Sets the customerReadRQ value for this CustomerRead.
     * 
     * @param customerReadRQ
     */
    public void setCustomerReadRQ(es.juniper.www.webservice._2007.JP_CustomerRead customerReadRQ) {
        this.customerReadRQ = customerReadRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CustomerRead)) return false;
        CustomerRead other = (CustomerRead) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.customerReadRQ==null && other.getCustomerReadRQ()==null) || 
             (this.customerReadRQ!=null &&
              this.customerReadRQ.equals(other.getCustomerReadRQ())));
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
        if (getCustomerReadRQ() != null) {
            _hashCode += getCustomerReadRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CustomerRead.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CustomerRead"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("customerReadRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CustomerReadRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerRead"));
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
