/**
 * JP_TransferBookingRuleRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferBookingRuleRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TransferRuleOptionRQ transferRuleOption;

    public JP_TransferBookingRuleRequest() {
    }

    public JP_TransferBookingRuleRequest(
           es.juniper.www.webservice._2007.JP_TransferRuleOptionRQ transferRuleOption) {
           this.transferRuleOption = transferRuleOption;
    }


    /**
     * Gets the transferRuleOption value for this JP_TransferBookingRuleRequest.
     * 
     * @return transferRuleOption
     */
    public es.juniper.www.webservice._2007.JP_TransferRuleOptionRQ getTransferRuleOption() {
        return transferRuleOption;
    }


    /**
     * Sets the transferRuleOption value for this JP_TransferBookingRuleRequest.
     * 
     * @param transferRuleOption
     */
    public void setTransferRuleOption(es.juniper.www.webservice._2007.JP_TransferRuleOptionRQ transferRuleOption) {
        this.transferRuleOption = transferRuleOption;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferBookingRuleRequest)) return false;
        JP_TransferBookingRuleRequest other = (JP_TransferBookingRuleRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transferRuleOption==null && other.getTransferRuleOption()==null) || 
             (this.transferRuleOption!=null &&
              this.transferRuleOption.equals(other.getTransferRuleOption())));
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
        if (getTransferRuleOption() != null) {
            _hashCode += getTransferRuleOption().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferBookingRuleRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingRuleRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferRuleOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferRuleOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferRuleOptionRQ"));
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
