/**
 * JP_PackageElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageElement  extends es.juniper.www.webservice._2007.JP_BaseElement  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageBookingInfo packageBookingInfo;

    private es.juniper.www.webservice._2007.JP_TransferBookingInfo[] transfersBookingInfo;

    private es.juniper.www.webservice._2007.JP_ServiceBookingInfo[] servicesBookingInfo;

    public JP_PackageElement() {
    }

    public JP_PackageElement(
           java.lang.String elementId,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           java.lang.String externalItemReference,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard,
           es.juniper.www.webservice._2007.JP_PackageBookingInfo packageBookingInfo,
           es.juniper.www.webservice._2007.JP_TransferBookingInfo[] transfersBookingInfo,
           es.juniper.www.webservice._2007.JP_ServiceBookingInfo[] servicesBookingInfo) {
        super(
            elementId,
            bookingCode,
            externalItemReference,
            relPaxesDist,
            comments,
            creditCard);
        this.packageBookingInfo = packageBookingInfo;
        this.transfersBookingInfo = transfersBookingInfo;
        this.servicesBookingInfo = servicesBookingInfo;
    }


    /**
     * Gets the packageBookingInfo value for this JP_PackageElement.
     * 
     * @return packageBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_PackageBookingInfo getPackageBookingInfo() {
        return packageBookingInfo;
    }


    /**
     * Sets the packageBookingInfo value for this JP_PackageElement.
     * 
     * @param packageBookingInfo
     */
    public void setPackageBookingInfo(es.juniper.www.webservice._2007.JP_PackageBookingInfo packageBookingInfo) {
        this.packageBookingInfo = packageBookingInfo;
    }


    /**
     * Gets the transfersBookingInfo value for this JP_PackageElement.
     * 
     * @return transfersBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_TransferBookingInfo[] getTransfersBookingInfo() {
        return transfersBookingInfo;
    }


    /**
     * Sets the transfersBookingInfo value for this JP_PackageElement.
     * 
     * @param transfersBookingInfo
     */
    public void setTransfersBookingInfo(es.juniper.www.webservice._2007.JP_TransferBookingInfo[] transfersBookingInfo) {
        this.transfersBookingInfo = transfersBookingInfo;
    }


    /**
     * Gets the servicesBookingInfo value for this JP_PackageElement.
     * 
     * @return servicesBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceBookingInfo[] getServicesBookingInfo() {
        return servicesBookingInfo;
    }


    /**
     * Sets the servicesBookingInfo value for this JP_PackageElement.
     * 
     * @param servicesBookingInfo
     */
    public void setServicesBookingInfo(es.juniper.www.webservice._2007.JP_ServiceBookingInfo[] servicesBookingInfo) {
        this.servicesBookingInfo = servicesBookingInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageElement)) return false;
        JP_PackageElement other = (JP_PackageElement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.packageBookingInfo==null && other.getPackageBookingInfo()==null) || 
             (this.packageBookingInfo!=null &&
              this.packageBookingInfo.equals(other.getPackageBookingInfo()))) &&
            ((this.transfersBookingInfo==null && other.getTransfersBookingInfo()==null) || 
             (this.transfersBookingInfo!=null &&
              java.util.Arrays.equals(this.transfersBookingInfo, other.getTransfersBookingInfo()))) &&
            ((this.servicesBookingInfo==null && other.getServicesBookingInfo()==null) || 
             (this.servicesBookingInfo!=null &&
              java.util.Arrays.equals(this.servicesBookingInfo, other.getServicesBookingInfo())));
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
        if (getPackageBookingInfo() != null) {
            _hashCode += getPackageBookingInfo().hashCode();
        }
        if (getTransfersBookingInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransfersBookingInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransfersBookingInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServicesBookingInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServicesBookingInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServicesBookingInfo(), i);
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
        new org.apache.axis.description.TypeDesc(JP_PackageElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageElement"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transfersBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransfersBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferBookingInfo"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicesBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServicesBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceBookingInfo"));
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
