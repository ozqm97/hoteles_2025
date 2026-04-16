/**
 * FinalCustomerSaveResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class FinalCustomerSaveResponse  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult finalCustomerSaveRS;

    public FinalCustomerSaveResponse() {
    }

    public FinalCustomerSaveResponse(
           es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult finalCustomerSaveRS) {
           this.finalCustomerSaveRS = finalCustomerSaveRS;
    }


    /**
     * Gets the finalCustomerSaveRS value for this FinalCustomerSaveResponse.
     * 
     * @return finalCustomerSaveRS
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult getFinalCustomerSaveRS() {
        return finalCustomerSaveRS;
    }


    /**
     * Sets the finalCustomerSaveRS value for this FinalCustomerSaveResponse.
     * 
     * @param finalCustomerSaveRS
     */
    public void setFinalCustomerSaveRS(es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult finalCustomerSaveRS) {
        this.finalCustomerSaveRS = finalCustomerSaveRS;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FinalCustomerSaveResponse)) return false;
        FinalCustomerSaveResponse other = (FinalCustomerSaveResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.finalCustomerSaveRS==null && other.getFinalCustomerSaveRS()==null) || 
             (this.finalCustomerSaveRS!=null &&
              this.finalCustomerSaveRS.equals(other.getFinalCustomerSaveRS())));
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
        if (getFinalCustomerSaveRS() != null) {
            _hashCode += getFinalCustomerSaveRS().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FinalCustomerSaveResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FinalCustomerSaveResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("finalCustomerSaveRS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerSaveRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerSaveResult"));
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
