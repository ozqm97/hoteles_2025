/**
 * JP_HotelModifyAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelModifyAdvancedOptions  extends es.juniper.www.webservice._2007.JP_ModifyAdvancedOptions  implements java.io.Serializable {
    private java.lang.Boolean showHotelInfo;

    public JP_HotelModifyAdvancedOptions() {
    }

    public JP_HotelModifyAdvancedOptions(
           java.lang.String useCurrency,
           es.juniper.www.webservice._2007.JP_SendMailTo sendMailTo,
           java.lang.Boolean showBreakdownPrice,
           java.lang.Boolean showHotelInfo) {
        super(
            useCurrency,
            sendMailTo,
            showBreakdownPrice);
        this.showHotelInfo = showHotelInfo;
    }


    /**
     * Gets the showHotelInfo value for this JP_HotelModifyAdvancedOptions.
     * 
     * @return showHotelInfo
     */
    public java.lang.Boolean getShowHotelInfo() {
        return showHotelInfo;
    }


    /**
     * Sets the showHotelInfo value for this JP_HotelModifyAdvancedOptions.
     * 
     * @param showHotelInfo
     */
    public void setShowHotelInfo(java.lang.Boolean showHotelInfo) {
        this.showHotelInfo = showHotelInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelModifyAdvancedOptions)) return false;
        JP_HotelModifyAdvancedOptions other = (JP_HotelModifyAdvancedOptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.showHotelInfo==null && other.getShowHotelInfo()==null) || 
             (this.showHotelInfo!=null &&
              this.showHotelInfo.equals(other.getShowHotelInfo())));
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
        if (getShowHotelInfo() != null) {
            _hashCode += getShowHotelInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelModifyAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelModifyAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("showHotelInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShowHotelInfo"));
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
