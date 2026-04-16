/**
 * JP_ServicesAvailAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServicesAvailAdvancedOptions  extends es.juniper.www.webservice._2007.JP_AvailAdvancedOptions  implements java.io.Serializable {
    private java.lang.Boolean showCancellationPolicies;

    private java.lang.Boolean showCompleteInfo;

    public JP_ServicesAvailAdvancedOptions() {
    }

    public JP_ServicesAvailAdvancedOptions(
           java.lang.Boolean calendarSearch,
           java.lang.String useCurrency,
           java.lang.Boolean showBreakdownPrice,
           java.lang.Boolean showCancellationPolicies,
           java.lang.Boolean showCompleteInfo) {
        super(
            calendarSearch,
            useCurrency,
            showBreakdownPrice);
        this.showCancellationPolicies = showCancellationPolicies;
        this.showCompleteInfo = showCompleteInfo;
    }


    /**
     * Gets the showCancellationPolicies value for this JP_ServicesAvailAdvancedOptions.
     * 
     * @return showCancellationPolicies
     */
    public java.lang.Boolean getShowCancellationPolicies() {
        return showCancellationPolicies;
    }


    /**
     * Sets the showCancellationPolicies value for this JP_ServicesAvailAdvancedOptions.
     * 
     * @param showCancellationPolicies
     */
    public void setShowCancellationPolicies(java.lang.Boolean showCancellationPolicies) {
        this.showCancellationPolicies = showCancellationPolicies;
    }


    /**
     * Gets the showCompleteInfo value for this JP_ServicesAvailAdvancedOptions.
     * 
     * @return showCompleteInfo
     */
    public java.lang.Boolean getShowCompleteInfo() {
        return showCompleteInfo;
    }


    /**
     * Sets the showCompleteInfo value for this JP_ServicesAvailAdvancedOptions.
     * 
     * @param showCompleteInfo
     */
    public void setShowCompleteInfo(java.lang.Boolean showCompleteInfo) {
        this.showCompleteInfo = showCompleteInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServicesAvailAdvancedOptions)) return false;
        JP_ServicesAvailAdvancedOptions other = (JP_ServicesAvailAdvancedOptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.showCancellationPolicies==null && other.getShowCancellationPolicies()==null) || 
             (this.showCancellationPolicies!=null &&
              this.showCancellationPolicies.equals(other.getShowCancellationPolicies()))) &&
            ((this.showCompleteInfo==null && other.getShowCompleteInfo()==null) || 
             (this.showCompleteInfo!=null &&
              this.showCompleteInfo.equals(other.getShowCompleteInfo())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getShowCancellationPolicies() != null) {
            _hashCode += getShowCancellationPolicies().hashCode();
        }
        if (getShowCompleteInfo() != null) {
            _hashCode += getShowCompleteInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServicesAvailAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicesAvailAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("showCancellationPolicies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShowCancellationPolicies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("showCompleteInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShowCompleteInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
