/**
 * JP_PriceInformationVisa.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PriceInformationVisa  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_VisaInfo visaInfo;

    private es.juniper.www.webservice._2007.JP_VisaOption[] visaOptions;

    public JP_PriceInformationVisa() {
    }

    public JP_PriceInformationVisa(
           es.juniper.www.webservice._2007.JP_VisaInfo visaInfo,
           es.juniper.www.webservice._2007.JP_VisaOption[] visaOptions) {
           this.visaInfo = visaInfo;
           this.visaOptions = visaOptions;
    }


    /**
     * Gets the visaInfo value for this JP_PriceInformationVisa.
     * 
     * @return visaInfo
     */
    public es.juniper.www.webservice._2007.JP_VisaInfo getVisaInfo() {
        return visaInfo;
    }


    /**
     * Sets the visaInfo value for this JP_PriceInformationVisa.
     * 
     * @param visaInfo
     */
    public void setVisaInfo(es.juniper.www.webservice._2007.JP_VisaInfo visaInfo) {
        this.visaInfo = visaInfo;
    }


    /**
     * Gets the visaOptions value for this JP_PriceInformationVisa.
     * 
     * @return visaOptions
     */
    public es.juniper.www.webservice._2007.JP_VisaOption[] getVisaOptions() {
        return visaOptions;
    }


    /**
     * Sets the visaOptions value for this JP_PriceInformationVisa.
     * 
     * @param visaOptions
     */
    public void setVisaOptions(es.juniper.www.webservice._2007.JP_VisaOption[] visaOptions) {
        this.visaOptions = visaOptions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PriceInformationVisa)) return false;
        JP_PriceInformationVisa other = (JP_PriceInformationVisa) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.visaInfo==null && other.getVisaInfo()==null) || 
             (this.visaInfo!=null &&
              this.visaInfo.equals(other.getVisaInfo()))) &&
            ((this.visaOptions==null && other.getVisaOptions()==null) || 
             (this.visaOptions!=null &&
              java.util.Arrays.equals(this.visaOptions, other.getVisaOptions())));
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
        if (getVisaInfo() != null) {
            _hashCode += getVisaInfo().hashCode();
        }
        if (getVisaOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getVisaOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getVisaOptions(), i);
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
        new org.apache.axis.description.TypeDesc(JP_PriceInformationVisa.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationVisa"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaOption"));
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
