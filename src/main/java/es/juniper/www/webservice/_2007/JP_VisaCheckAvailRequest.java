/**
 * JP_VisaCheckAvailRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaCheckAvailRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_VisaOptionRQ visaCheckOption;

    public JP_VisaCheckAvailRequest() {
    }

    public JP_VisaCheckAvailRequest(
           es.juniper.www.webservice._2007.JP_VisaOptionRQ visaCheckOption) {
           this.visaCheckOption = visaCheckOption;
    }


    /**
     * Gets the visaCheckOption value for this JP_VisaCheckAvailRequest.
     * 
     * @return visaCheckOption
     */
    public es.juniper.www.webservice._2007.JP_VisaOptionRQ getVisaCheckOption() {
        return visaCheckOption;
    }


    /**
     * Sets the visaCheckOption value for this JP_VisaCheckAvailRequest.
     * 
     * @param visaCheckOption
     */
    public void setVisaCheckOption(es.juniper.www.webservice._2007.JP_VisaOptionRQ visaCheckOption) {
        this.visaCheckOption = visaCheckOption;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaCheckAvailRequest)) return false;
        JP_VisaCheckAvailRequest other = (JP_VisaCheckAvailRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.visaCheckOption==null && other.getVisaCheckOption()==null) || 
             (this.visaCheckOption!=null &&
              this.visaCheckOption.equals(other.getVisaCheckOption())));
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
        if (getVisaCheckOption() != null) {
            _hashCode += getVisaCheckOption().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_VisaCheckAvailRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCheckAvailRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaCheckOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaCheckOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaOptionRQ"));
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
