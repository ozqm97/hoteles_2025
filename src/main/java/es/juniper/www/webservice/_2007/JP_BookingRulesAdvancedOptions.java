/**
 * JP_BookingRulesAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JP_BookingRulesAdvancedOptions  extends es.juniper.www.webservice._2007.JP_BaseAdvancedOptions  implements java.io.Serializable {
    private java.lang.String useCurrency;

    private java.lang.Boolean showOnlyBasicInfo;

    private es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement changeFirstDaySupplement;

    private java.lang.Boolean showBreakdownPrice;

    public JP_BookingRulesAdvancedOptions() {
    }

    public JP_BookingRulesAdvancedOptions(
           java.lang.String useCurrency,
           java.lang.Boolean showOnlyBasicInfo,
           es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement changeFirstDaySupplement,
           java.lang.Boolean showBreakdownPrice) {
        this.useCurrency = useCurrency;
        this.showOnlyBasicInfo = showOnlyBasicInfo;
        this.changeFirstDaySupplement = changeFirstDaySupplement;
        this.showBreakdownPrice = showBreakdownPrice;
    }


    /**
     * Gets the useCurrency value for this JP_BookingRulesAdvancedOptions.
     * 
     * @return useCurrency
     */
    public java.lang.String getUseCurrency() {
        return useCurrency;
    }


    /**
     * Sets the useCurrency value for this JP_BookingRulesAdvancedOptions.
     * 
     * @param useCurrency
     */
    public void setUseCurrency(java.lang.String useCurrency) {
        this.useCurrency = useCurrency;
    }


    /**
     * Gets the showOnlyBasicInfo value for this JP_BookingRulesAdvancedOptions.
     * 
     * @return showOnlyBasicInfo
     */
    public java.lang.Boolean getShowOnlyBasicInfo() {
        return showOnlyBasicInfo;
    }


    /**
     * Sets the showOnlyBasicInfo value for this JP_BookingRulesAdvancedOptions.
     * 
     * @param showOnlyBasicInfo
     */
    public void setShowOnlyBasicInfo(java.lang.Boolean showOnlyBasicInfo) {
        this.showOnlyBasicInfo = showOnlyBasicInfo;
    }


    /**
     * Gets the changeFirstDaySupplement value for this JP_BookingRulesAdvancedOptions.
     * 
     * @return changeFirstDaySupplement
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement getChangeFirstDaySupplement() {
        return changeFirstDaySupplement;
    }


    /**
     * Sets the changeFirstDaySupplement value for this JP_BookingRulesAdvancedOptions.
     * 
     * @param changeFirstDaySupplement
     */
    public void setChangeFirstDaySupplement(es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement changeFirstDaySupplement) {
        this.changeFirstDaySupplement = changeFirstDaySupplement;
    }


    /**
     * Gets the showBreakdownPrice value for this JP_BookingRulesAdvancedOptions.
     * 
     * @return showBreakdownPrice
     */
    public java.lang.Boolean getShowBreakdownPrice() {
        return showBreakdownPrice;
    }


    /**
     * Sets the showBreakdownPrice value for this JP_BookingRulesAdvancedOptions.
     * 
     * @param showBreakdownPrice
     */
    public void setShowBreakdownPrice(java.lang.Boolean showBreakdownPrice) {
        this.showBreakdownPrice = showBreakdownPrice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BookingRulesAdvancedOptions)) return false;
        JP_BookingRulesAdvancedOptions other = (JP_BookingRulesAdvancedOptions) obj;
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
            ((this.showOnlyBasicInfo==null && other.getShowOnlyBasicInfo()==null) || 
             (this.showOnlyBasicInfo!=null &&
              this.showOnlyBasicInfo.equals(other.getShowOnlyBasicInfo()))) &&
            ((this.changeFirstDaySupplement==null && other.getChangeFirstDaySupplement()==null) || 
             (this.changeFirstDaySupplement!=null &&
              this.changeFirstDaySupplement.equals(other.getChangeFirstDaySupplement()))) &&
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
        if (getShowOnlyBasicInfo() != null) {
            _hashCode += getShowOnlyBasicInfo().hashCode();
        }
        if (getChangeFirstDaySupplement() != null) {
            _hashCode += getChangeFirstDaySupplement().hashCode();
        }
        if (getShowBreakdownPrice() != null) {
            _hashCode += getShowBreakdownPrice().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BookingRulesAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRulesAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("useCurrency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UseCurrency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("showOnlyBasicInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShowOnlyBasicInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("changeFirstDaySupplement");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChangeFirstDaySupplement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingRulesAdvancedOptions>ChangeFirstDaySupplement"));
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
