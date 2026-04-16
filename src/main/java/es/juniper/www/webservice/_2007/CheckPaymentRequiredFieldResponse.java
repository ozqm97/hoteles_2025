/**
 * CheckPaymentRequiredFieldResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class CheckPaymentRequiredFieldResponse  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS checkPaymentRequiredFieldsRS;

    public CheckPaymentRequiredFieldResponse() {
    }

    public CheckPaymentRequiredFieldResponse(
           es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS checkPaymentRequiredFieldsRS) {
           this.checkPaymentRequiredFieldsRS = checkPaymentRequiredFieldsRS;
    }


    /**
     * Gets the checkPaymentRequiredFieldsRS value for this CheckPaymentRequiredFieldResponse.
     * 
     * @return checkPaymentRequiredFieldsRS
     */
    public es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS getCheckPaymentRequiredFieldsRS() {
        return checkPaymentRequiredFieldsRS;
    }


    /**
     * Sets the checkPaymentRequiredFieldsRS value for this CheckPaymentRequiredFieldResponse.
     * 
     * @param checkPaymentRequiredFieldsRS
     */
    public void setCheckPaymentRequiredFieldsRS(es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS checkPaymentRequiredFieldsRS) {
        this.checkPaymentRequiredFieldsRS = checkPaymentRequiredFieldsRS;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CheckPaymentRequiredFieldResponse)) return false;
        CheckPaymentRequiredFieldResponse other = (CheckPaymentRequiredFieldResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.checkPaymentRequiredFieldsRS==null && other.getCheckPaymentRequiredFieldsRS()==null) || 
             (this.checkPaymentRequiredFieldsRS!=null &&
              this.checkPaymentRequiredFieldsRS.equals(other.getCheckPaymentRequiredFieldsRS())));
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
        if (getCheckPaymentRequiredFieldsRS() != null) {
            _hashCode += getCheckPaymentRequiredFieldsRS().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CheckPaymentRequiredFieldResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CheckPaymentRequiredFieldResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkPaymentRequiredFieldsRS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentRequiredFieldsRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRequiredFieldsRS"));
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
