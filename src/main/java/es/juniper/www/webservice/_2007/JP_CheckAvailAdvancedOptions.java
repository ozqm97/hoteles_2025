/**
 * JP_CheckAvailAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JP_CheckAvailAdvancedOptions  extends es.juniper.www.webservice._2007.JP_BaseAdvancedOptions  implements java.io.Serializable {
    private java.lang.String useCurrency;

    private java.lang.Boolean showBreakdownPrice;

    public JP_CheckAvailAdvancedOptions() {
    }

    public JP_CheckAvailAdvancedOptions(
           java.lang.String useCurrency,
           java.lang.Boolean showBreakdownPrice) {
        this.useCurrency = useCurrency;
        this.showBreakdownPrice = showBreakdownPrice;
    }


    /**
     * Gets the useCurrency value for this JP_CheckAvailAdvancedOptions.
     * 
     * @return useCurrency
     */
    public java.lang.String getUseCurrency() {
        return useCurrency;
    }


    /**
     * Sets the useCurrency value for this JP_CheckAvailAdvancedOptions.
     * 
     * @param useCurrency
     */
    public void setUseCurrency(java.lang.String useCurrency) {
        this.useCurrency = useCurrency;
    }


    /**
     * Gets the showBreakdownPrice value for this JP_CheckAvailAdvancedOptions.
     * 
     * @return showBreakdownPrice
     */
    public java.lang.Boolean getShowBreakdownPrice() {
        return showBreakdownPrice;
    }


    /**
     * Sets the showBreakdownPrice value for this JP_CheckAvailAdvancedOptions.
     * 
     * @param showBreakdownPrice
     */
    public void setShowBreakdownPrice(java.lang.Boolean showBreakdownPrice) {
        this.showBreakdownPrice = showBreakdownPrice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CheckAvailAdvancedOptions)) return false;
        JP_CheckAvailAdvancedOptions other = (JP_CheckAvailAdvancedOptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.useCurrency==null && other.getUseCurrency()==null) || 
             (this.useCurrency!=null &&
              this.useCurrency.equals(other.getUseCurrency()))) &&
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
        if (getUseCurrency() != null) {
            _hashCode += getUseCurrency().hashCode();
        }
        if (getShowBreakdownPrice() != null) {
            _hashCode += getShowBreakdownPrice().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CheckAvailAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckAvailAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("useCurrency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UseCurrency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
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
