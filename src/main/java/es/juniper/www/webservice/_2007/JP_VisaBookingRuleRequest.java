/**
 * JP_VisaBookingRuleRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaBookingRuleRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_VisaRuleOptionRQ visaRuleOption;

    public JP_VisaBookingRuleRequest() {
    }

    public JP_VisaBookingRuleRequest(
           es.juniper.www.webservice._2007.JP_VisaRuleOptionRQ visaRuleOption) {
           this.visaRuleOption = visaRuleOption;
    }


    /**
     * Gets the visaRuleOption value for this JP_VisaBookingRuleRequest.
     * 
     * @return visaRuleOption
     */
    public es.juniper.www.webservice._2007.JP_VisaRuleOptionRQ getVisaRuleOption() {
        return visaRuleOption;
    }


    /**
     * Sets the visaRuleOption value for this JP_VisaBookingRuleRequest.
     * 
     * @param visaRuleOption
     */
    public void setVisaRuleOption(es.juniper.www.webservice._2007.JP_VisaRuleOptionRQ visaRuleOption) {
        this.visaRuleOption = visaRuleOption;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaBookingRuleRequest)) return false;
        JP_VisaBookingRuleRequest other = (JP_VisaBookingRuleRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.visaRuleOption==null && other.getVisaRuleOption()==null) || 
             (this.visaRuleOption!=null &&
              this.visaRuleOption.equals(other.getVisaRuleOption())));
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
        if (getVisaRuleOption() != null) {
            _hashCode += getVisaRuleOption().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_VisaBookingRuleRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingRuleRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaRuleOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaRuleOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaRuleOptionRQ"));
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
