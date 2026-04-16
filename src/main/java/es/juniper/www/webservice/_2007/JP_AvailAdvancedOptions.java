/**
 * JP_AvailAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JP_AvailAdvancedOptions  extends es.juniper.www.webservice._2007.JP_BaseAdvancedOptions  implements java.io.Serializable {
    private java.lang.Boolean calendarSearch;

    private java.lang.String useCurrency;

    private java.lang.Boolean showBreakdownPrice;

    public JP_AvailAdvancedOptions() {
    }

    public JP_AvailAdvancedOptions(
           java.lang.Boolean calendarSearch,
           java.lang.String useCurrency,
           java.lang.Boolean showBreakdownPrice) {
        this.calendarSearch = calendarSearch;
        this.useCurrency = useCurrency;
        this.showBreakdownPrice = showBreakdownPrice;
    }


    /**
     * Gets the calendarSearch value for this JP_AvailAdvancedOptions.
     * 
     * @return calendarSearch
     */
    public java.lang.Boolean getCalendarSearch() {
        return calendarSearch;
    }


    /**
     * Sets the calendarSearch value for this JP_AvailAdvancedOptions.
     * 
     * @param calendarSearch
     */
    public void setCalendarSearch(java.lang.Boolean calendarSearch) {
        this.calendarSearch = calendarSearch;
    }


    /**
     * Gets the useCurrency value for this JP_AvailAdvancedOptions.
     * 
     * @return useCurrency
     */
    public java.lang.String getUseCurrency() {
        return useCurrency;
    }


    /**
     * Sets the useCurrency value for this JP_AvailAdvancedOptions.
     * 
     * @param useCurrency
     */
    public void setUseCurrency(java.lang.String useCurrency) {
        this.useCurrency = useCurrency;
    }


    /**
     * Gets the showBreakdownPrice value for this JP_AvailAdvancedOptions.
     * 
     * @return showBreakdownPrice
     */
    public java.lang.Boolean getShowBreakdownPrice() {
        return showBreakdownPrice;
    }


    /**
     * Sets the showBreakdownPrice value for this JP_AvailAdvancedOptions.
     * 
     * @param showBreakdownPrice
     */
    public void setShowBreakdownPrice(java.lang.Boolean showBreakdownPrice) {
        this.showBreakdownPrice = showBreakdownPrice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_AvailAdvancedOptions)) return false;
        JP_AvailAdvancedOptions other = (JP_AvailAdvancedOptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.calendarSearch==null && other.getCalendarSearch()==null) || 
             (this.calendarSearch!=null &&
              this.calendarSearch.equals(other.getCalendarSearch()))) &&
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
        if (getCalendarSearch() != null) {
            _hashCode += getCalendarSearch().hashCode();
        }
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
        new org.apache.axis.description.TypeDesc(JP_AvailAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("calendarSearch");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CalendarSearch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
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
