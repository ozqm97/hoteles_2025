/**
 * JP_ReadAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ReadAdvancedOptions  extends es.juniper.www.webservice._2007.JP_BaseAdvancedOptions  implements java.io.Serializable {
    private java.lang.Boolean showBreakdownPrice;

    public JP_ReadAdvancedOptions() {
    }

    public JP_ReadAdvancedOptions(
           java.lang.Boolean showBreakdownPrice) {
        this.showBreakdownPrice = showBreakdownPrice;
    }


    /**
     * Gets the showBreakdownPrice value for this JP_ReadAdvancedOptions.
     * 
     * @return showBreakdownPrice
     */
    public java.lang.Boolean getShowBreakdownPrice() {
        return showBreakdownPrice;
    }


    /**
     * Sets the showBreakdownPrice value for this JP_ReadAdvancedOptions.
     * 
     * @param showBreakdownPrice
     */
    public void setShowBreakdownPrice(java.lang.Boolean showBreakdownPrice) {
        this.showBreakdownPrice = showBreakdownPrice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ReadAdvancedOptions)) return false;
        JP_ReadAdvancedOptions other = (JP_ReadAdvancedOptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.showBreakdownPrice==null && other.getShowBreakdownPrice()==null) || 
             (this.showBreakdownPrice!=null &&
              this.showBreakdownPrice.equals(other.getShowBreakdownPrice())));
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
        if (getShowBreakdownPrice() != null) {
            _hashCode += getShowBreakdownPrice().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ReadAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ReadAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("showBreakdownPrice");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShowBreakdownPrice"));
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
