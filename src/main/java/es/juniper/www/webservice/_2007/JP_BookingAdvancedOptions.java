/**
 * JP_BookingAdvancedOptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JP_BookingAdvancedOptions  extends es.juniper.www.webservice._2007.JP_BaseAdvancedOptions  implements java.io.Serializable {
    private java.lang.String useCurrency;

    private es.juniper.www.webservice._2007.JP_SendMailTo sendMailTo;

    private java.lang.Boolean showBreakdownPrice;

    public JP_BookingAdvancedOptions() {
    }

    public JP_BookingAdvancedOptions(
           java.lang.String useCurrency,
           es.juniper.www.webservice._2007.JP_SendMailTo sendMailTo,
           java.lang.Boolean showBreakdownPrice) {
        this.useCurrency = useCurrency;
        this.sendMailTo = sendMailTo;
        this.showBreakdownPrice = showBreakdownPrice;
    }


    /**
     * Gets the useCurrency value for this JP_BookingAdvancedOptions.
     * 
     * @return useCurrency
     */
    public java.lang.String getUseCurrency() {
        return useCurrency;
    }


    /**
     * Sets the useCurrency value for this JP_BookingAdvancedOptions.
     * 
     * @param useCurrency
     */
    public void setUseCurrency(java.lang.String useCurrency) {
        this.useCurrency = useCurrency;
    }


    /**
     * Gets the sendMailTo value for this JP_BookingAdvancedOptions.
     * 
     * @return sendMailTo
     */
    public es.juniper.www.webservice._2007.JP_SendMailTo getSendMailTo() {
        return sendMailTo;
    }


    /**
     * Sets the sendMailTo value for this JP_BookingAdvancedOptions.
     * 
     * @param sendMailTo
     */
    public void setSendMailTo(es.juniper.www.webservice._2007.JP_SendMailTo sendMailTo) {
        this.sendMailTo = sendMailTo;
    }


    /**
     * Gets the showBreakdownPrice value for this JP_BookingAdvancedOptions.
     * 
     * @return showBreakdownPrice
     */
    public java.lang.Boolean getShowBreakdownPrice() {
        return showBreakdownPrice;
    }


    /**
     * Sets the showBreakdownPrice value for this JP_BookingAdvancedOptions.
     * 
     * @param showBreakdownPrice
     */
    public void setShowBreakdownPrice(java.lang.Boolean showBreakdownPrice) {
        this.showBreakdownPrice = showBreakdownPrice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BookingAdvancedOptions)) return false;
        JP_BookingAdvancedOptions other = (JP_BookingAdvancedOptions) obj;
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
            ((this.sendMailTo==null && other.getSendMailTo()==null) || 
             (this.sendMailTo!=null &&
              this.sendMailTo.equals(other.getSendMailTo()))) &&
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
        if (getSendMailTo() != null) {
            _hashCode += getSendMailTo().hashCode();
        }
        if (getShowBreakdownPrice() != null) {
            _hashCode += getShowBreakdownPrice().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BookingAdvancedOptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingAdvancedOptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("useCurrency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UseCurrency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sendMailTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SendMailTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SendMailTo"));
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
