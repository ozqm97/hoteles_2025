/**
 * JP_TransferCheckAvailRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferCheckAvailRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TransferOptionRQ transferCheckOption;

    public JP_TransferCheckAvailRequest() {
    }

    public JP_TransferCheckAvailRequest(
           es.juniper.www.webservice._2007.JP_TransferOptionRQ transferCheckOption) {
           this.transferCheckOption = transferCheckOption;
    }


    /**
     * Gets the transferCheckOption value for this JP_TransferCheckAvailRequest.
     * 
     * @return transferCheckOption
     */
    public es.juniper.www.webservice._2007.JP_TransferOptionRQ getTransferCheckOption() {
        return transferCheckOption;
    }


    /**
     * Sets the transferCheckOption value for this JP_TransferCheckAvailRequest.
     * 
     * @param transferCheckOption
     */
    public void setTransferCheckOption(es.juniper.www.webservice._2007.JP_TransferOptionRQ transferCheckOption) {
        this.transferCheckOption = transferCheckOption;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferCheckAvailRequest)) return false;
        JP_TransferCheckAvailRequest other = (JP_TransferCheckAvailRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transferCheckOption==null && other.getTransferCheckOption()==null) || 
             (this.transferCheckOption!=null &&
              this.transferCheckOption.equals(other.getTransferCheckOption())));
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
        if (getTransferCheckOption() != null) {
            _hashCode += getTransferCheckOption().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferCheckAvailRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferCheckAvailRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferCheckOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferCheckOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOptionRQ"));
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
