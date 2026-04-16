/**
 * JP_Warnings.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Warnings  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_WarningType[] warning;

    private es.juniper.www.webservice._2007.JP_CancelInformation[] cancelInfo;

    public JP_Warnings() {
    }

    public JP_Warnings(
           es.juniper.www.webservice._2007.JP_WarningType[] warning,
           es.juniper.www.webservice._2007.JP_CancelInformation[] cancelInfo) {
           this.warning = warning;
           this.cancelInfo = cancelInfo;
    }


    /**
     * Gets the warning value for this JP_Warnings.
     * 
     * @return warning
     */
    public es.juniper.www.webservice._2007.JP_WarningType[] getWarning() {
        return warning;
    }


    /**
     * Sets the warning value for this JP_Warnings.
     * 
     * @param warning
     */
    public void setWarning(es.juniper.www.webservice._2007.JP_WarningType[] warning) {
        this.warning = warning;
    }

    public es.juniper.www.webservice._2007.JP_WarningType getWarning(int i) {
        return this.warning[i];
    }

    public void setWarning(int i, es.juniper.www.webservice._2007.JP_WarningType _value) {
        this.warning[i] = _value;
    }


    /**
     * Gets the cancelInfo value for this JP_Warnings.
     * 
     * @return cancelInfo
     */
    public es.juniper.www.webservice._2007.JP_CancelInformation[] getCancelInfo() {
        return cancelInfo;
    }


    /**
     * Sets the cancelInfo value for this JP_Warnings.
     * 
     * @param cancelInfo
     */
    public void setCancelInfo(es.juniper.www.webservice._2007.JP_CancelInformation[] cancelInfo) {
        this.cancelInfo = cancelInfo;
    }

    public es.juniper.www.webservice._2007.JP_CancelInformation getCancelInfo(int i) {
        return this.cancelInfo[i];
    }

    public void setCancelInfo(int i, es.juniper.www.webservice._2007.JP_CancelInformation _value) {
        this.cancelInfo[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Warnings)) return false;
        JP_Warnings other = (JP_Warnings) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.warning==null && other.getWarning()==null) || 
             (this.warning!=null &&
              java.util.Arrays.equals(this.warning, other.getWarning()))) &&
            ((this.cancelInfo==null && other.getCancelInfo()==null) || 
             (this.cancelInfo!=null &&
              java.util.Arrays.equals(this.cancelInfo, other.getCancelInfo())));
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
        if (getWarning() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getWarning());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getWarning(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCancelInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCancelInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCancelInfo(), i);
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
        new org.apache.axis.description.TypeDesc(JP_Warnings.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Warnings"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warning");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Warning"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancelInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancelInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelInformation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
