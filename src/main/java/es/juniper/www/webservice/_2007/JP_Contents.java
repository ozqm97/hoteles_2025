/**
 * JP_Contents.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Contents  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelContent[] hotelContent;

    private es.juniper.www.webservice._2007.JP_PackageContent[] packageContent;

    private es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] rentacarLocationContent;

    private es.juniper.www.webservice._2007.JP_ServiceContent[] serviceContent;

    private es.juniper.www.webservice._2007.JP_TransferContent[] transferContent;

    public JP_Contents() {
    }

    public JP_Contents(
           es.juniper.www.webservice._2007.JP_HotelContent[] hotelContent,
           es.juniper.www.webservice._2007.JP_PackageContent[] packageContent,
           es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] rentacarLocationContent,
           es.juniper.www.webservice._2007.JP_ServiceContent[] serviceContent,
           es.juniper.www.webservice._2007.JP_TransferContent[] transferContent) {
           this.hotelContent = hotelContent;
           this.packageContent = packageContent;
           this.rentacarLocationContent = rentacarLocationContent;
           this.serviceContent = serviceContent;
           this.transferContent = transferContent;
    }


    /**
     * Gets the hotelContent value for this JP_Contents.
     * 
     * @return hotelContent
     */
    public es.juniper.www.webservice._2007.JP_HotelContent[] getHotelContent() {
        return hotelContent;
    }


    /**
     * Sets the hotelContent value for this JP_Contents.
     * 
     * @param hotelContent
     */
    public void setHotelContent(es.juniper.www.webservice._2007.JP_HotelContent[] hotelContent) {
        this.hotelContent = hotelContent;
    }

    public es.juniper.www.webservice._2007.JP_HotelContent getHotelContent(int i) {
        return this.hotelContent[i];
    }

    public void setHotelContent(int i, es.juniper.www.webservice._2007.JP_HotelContent _value) {
        this.hotelContent[i] = _value;
    }


    /**
     * Gets the packageContent value for this JP_Contents.
     * 
     * @return packageContent
     */
    public es.juniper.www.webservice._2007.JP_PackageContent[] getPackageContent() {
        return packageContent;
    }


    /**
     * Sets the packageContent value for this JP_Contents.
     * 
     * @param packageContent
     */
    public void setPackageContent(es.juniper.www.webservice._2007.JP_PackageContent[] packageContent) {
        this.packageContent = packageContent;
    }

    public es.juniper.www.webservice._2007.JP_PackageContent getPackageContent(int i) {
        return this.packageContent[i];
    }

    public void setPackageContent(int i, es.juniper.www.webservice._2007.JP_PackageContent _value) {
        this.packageContent[i] = _value;
    }


    /**
     * Gets the rentacarLocationContent value for this JP_Contents.
     * 
     * @return rentacarLocationContent
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] getRentacarLocationContent() {
        return rentacarLocationContent;
    }


    /**
     * Sets the rentacarLocationContent value for this JP_Contents.
     * 
     * @param rentacarLocationContent
     */
    public void setRentacarLocationContent(es.juniper.www.webservice._2007.JP_RentacarLocationDetail[] rentacarLocationContent) {
        this.rentacarLocationContent = rentacarLocationContent;
    }

    public es.juniper.www.webservice._2007.JP_RentacarLocationDetail getRentacarLocationContent(int i) {
        return this.rentacarLocationContent[i];
    }

    public void setRentacarLocationContent(int i, es.juniper.www.webservice._2007.JP_RentacarLocationDetail _value) {
        this.rentacarLocationContent[i] = _value;
    }


    /**
     * Gets the serviceContent value for this JP_Contents.
     * 
     * @return serviceContent
     */
    public es.juniper.www.webservice._2007.JP_ServiceContent[] getServiceContent() {
        return serviceContent;
    }


    /**
     * Sets the serviceContent value for this JP_Contents.
     * 
     * @param serviceContent
     */
    public void setServiceContent(es.juniper.www.webservice._2007.JP_ServiceContent[] serviceContent) {
        this.serviceContent = serviceContent;
    }

    public es.juniper.www.webservice._2007.JP_ServiceContent getServiceContent(int i) {
        return this.serviceContent[i];
    }

    public void setServiceContent(int i, es.juniper.www.webservice._2007.JP_ServiceContent _value) {
        this.serviceContent[i] = _value;
    }


    /**
     * Gets the transferContent value for this JP_Contents.
     * 
     * @return transferContent
     */
    public es.juniper.www.webservice._2007.JP_TransferContent[] getTransferContent() {
        return transferContent;
    }


    /**
     * Sets the transferContent value for this JP_Contents.
     * 
     * @param transferContent
     */
    public void setTransferContent(es.juniper.www.webservice._2007.JP_TransferContent[] transferContent) {
        this.transferContent = transferContent;
    }

    public es.juniper.www.webservice._2007.JP_TransferContent getTransferContent(int i) {
        return this.transferContent[i];
    }

    public void setTransferContent(int i, es.juniper.www.webservice._2007.JP_TransferContent _value) {
        this.transferContent[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Contents)) return false;
        JP_Contents other = (JP_Contents) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelContent==null && other.getHotelContent()==null) || 
             (this.hotelContent!=null &&
              java.util.Arrays.equals(this.hotelContent, other.getHotelContent()))) &&
            ((this.packageContent==null && other.getPackageContent()==null) || 
             (this.packageContent!=null &&
              java.util.Arrays.equals(this.packageContent, other.getPackageContent()))) &&
            ((this.rentacarLocationContent==null && other.getRentacarLocationContent()==null) || 
             (this.rentacarLocationContent!=null &&
              java.util.Arrays.equals(this.rentacarLocationContent, other.getRentacarLocationContent()))) &&
            ((this.serviceContent==null && other.getServiceContent()==null) || 
             (this.serviceContent!=null &&
              java.util.Arrays.equals(this.serviceContent, other.getServiceContent()))) &&
            ((this.transferContent==null && other.getTransferContent()==null) || 
             (this.transferContent!=null &&
              java.util.Arrays.equals(this.transferContent, other.getTransferContent())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getHotelContent() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelContent());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelContent(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPackageContent() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackageContent());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackageContent(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRentacarLocationContent() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarLocationContent());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarLocationContent(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceContent() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceContent());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceContent(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTransferContent() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransferContent());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransferContent(), i);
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
        new org.apache.axis.description.TypeDesc(JP_Contents.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Contents"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarLocationContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
