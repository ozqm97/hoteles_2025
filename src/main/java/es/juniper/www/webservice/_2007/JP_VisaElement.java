/**
 * JP_VisaElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaElement  extends es.juniper.www.webservice._2007.JP_BaseElement  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_VisaBookingInfo visaBookingInfo;

    public JP_VisaElement() {
    }

    public JP_VisaElement(
           java.lang.String elementId,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           java.lang.String externalItemReference,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard,
           es.juniper.www.webservice._2007.JP_VisaBookingInfo visaBookingInfo) {
        super(
            elementId,
            bookingCode,
            externalItemReference,
            relPaxesDist,
            comments,
            creditCard);
        this.visaBookingInfo = visaBookingInfo;
    }


    /**
     * Gets the visaBookingInfo value for this JP_VisaElement.
     * 
     * @return visaBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_VisaBookingInfo getVisaBookingInfo() {
        return visaBookingInfo;
    }


    /**
     * Sets the visaBookingInfo value for this JP_VisaElement.
     * 
     * @param visaBookingInfo
     */
    public void setVisaBookingInfo(es.juniper.www.webservice._2007.JP_VisaBookingInfo visaBookingInfo) {
        this.visaBookingInfo = visaBookingInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaElement)) return false;
        JP_VisaElement other = (JP_VisaElement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.visaBookingInfo==null && other.getVisaBookingInfo()==null) || 
             (this.visaBookingInfo!=null &&
              this.visaBookingInfo.equals(other.getVisaBookingInfo())));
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
        if (getVisaBookingInfo() != null) {
            _hashCode += getVisaBookingInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_VisaElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaElement"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingInfo"));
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
