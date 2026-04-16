/**
 * JP_CruiseBookingRulesAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseBookingRulesAdvancedOptions  extends es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptions  implements java.io.Serializable {
    private java.lang.Boolean showCruiseInfo;

    public JP_CruiseBookingRulesAdvancedOptions() {
    }

    public JP_CruiseBookingRulesAdvancedOptions(
           java.lang.String useCurrency,
           java.lang.Boolean showOnlyBasicInfo,
           es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement changeFirstDaySupplement,
           java.lang.Boolean showBreakdownPrice,
           java.lang.Boolean showCruiseInfo) {
        super(
            useCurrency,
            showOnlyBasicInfo,
            changeFirstDaySupplement,
            showBreakdownPrice);
        this.showCruiseInfo = showCruiseInfo;
    }


    /**
     * Gets the showCruiseInfo value for this JP_CruiseBookingRulesAdvancedOptions.
     * 
     * @return showCruiseInfo
     */
    public java.lang.Boolean getShowCruiseInfo() {
        return showCruiseInfo;
    }


    /**
     * Sets the showCruiseInfo value for this JP_CruiseBookingRulesAdvancedOptions.
     * 
     * @param showCruiseInfo
     */
    public void setShowCruiseInfo(java.lang.Boolean showCruiseInfo) {
        this.showCruiseInfo = showCruiseInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseBookingRulesAdvancedOptions)) return false;
        JP_CruiseBookingRulesAdvancedOptions other = (JP_CruiseBookingRulesAdvancedOptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.showCruiseInfo==null && other.getShowCruiseInfo()==null) || 
             (this.showCruiseInfo!=null &&
              this.showCruiseInfo.equals(other.getShowCruiseInfo())));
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
        if (getShowCruiseInfo() != null) {
            _hashCode += getShowCruiseInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseBookingRulesAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBookingRulesAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("showCruiseInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShowCruiseInfo"));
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
