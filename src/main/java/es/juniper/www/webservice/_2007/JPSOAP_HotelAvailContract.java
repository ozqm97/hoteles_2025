/**
 * JPSOAP_HotelAvailContract.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelAvailContract  extends es.juniper.www.webservice._2007.JPSOAP_Contract  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_HotelAvailAllotment[] allotments;

    private es.juniper.www.webservice._2007.JPSOAP_HotelAvailStopSale[] stopSales;

    private es.juniper.www.webservice._2007.JPSOAP_HotelAvailRelease[] releases;

    private boolean onRequestAllowedWithoutAllotment;  // attribute

    public JPSOAP_HotelAvailContract() {
    }

    public JPSOAP_HotelAvailContract(
           java.lang.String code,
           java.lang.String hotelCode,
           java.lang.String hotelCodeEncrypt,
           boolean active,
           boolean delta,
           java.lang.String name,
           boolean onRequestAllowedWithoutAllotment,
           es.juniper.www.webservice._2007.JPSOAP_HotelAvailAllotment[] allotments,
           es.juniper.www.webservice._2007.JPSOAP_HotelAvailStopSale[] stopSales,
           es.juniper.www.webservice._2007.JPSOAP_HotelAvailRelease[] releases) {
        super(
            code,
            hotelCode,
            hotelCodeEncrypt,
            active,
            delta,
            name);
        this.onRequestAllowedWithoutAllotment = onRequestAllowedWithoutAllotment;
        this.allotments = allotments;
        this.stopSales = stopSales;
        this.releases = releases;
    }


    /**
     * Gets the allotments value for this JPSOAP_HotelAvailContract.
     * 
     * @return allotments
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelAvailAllotment[] getAllotments() {
        return allotments;
    }


    /**
     * Sets the allotments value for this JPSOAP_HotelAvailContract.
     * 
     * @param allotments
     */
    public void setAllotments(es.juniper.www.webservice._2007.JPSOAP_HotelAvailAllotment[] allotments) {
        this.allotments = allotments;
    }


    /**
     * Gets the stopSales value for this JPSOAP_HotelAvailContract.
     * 
     * @return stopSales
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelAvailStopSale[] getStopSales() {
        return stopSales;
    }


    /**
     * Sets the stopSales value for this JPSOAP_HotelAvailContract.
     * 
     * @param stopSales
     */
    public void setStopSales(es.juniper.www.webservice._2007.JPSOAP_HotelAvailStopSale[] stopSales) {
        this.stopSales = stopSales;
    }


    /**
     * Gets the releases value for this JPSOAP_HotelAvailContract.
     * 
     * @return releases
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelAvailRelease[] getReleases() {
        return releases;
    }


    /**
     * Sets the releases value for this JPSOAP_HotelAvailContract.
     * 
     * @param releases
     */
    public void setReleases(es.juniper.www.webservice._2007.JPSOAP_HotelAvailRelease[] releases) {
        this.releases = releases;
    }


    /**
     * Gets the onRequestAllowedWithoutAllotment value for this JPSOAP_HotelAvailContract.
     * 
     * @return onRequestAllowedWithoutAllotment
     */
    public boolean isOnRequestAllowedWithoutAllotment() {
        return onRequestAllowedWithoutAllotment;
    }


    /**
     * Sets the onRequestAllowedWithoutAllotment value for this JPSOAP_HotelAvailContract.
     * 
     * @param onRequestAllowedWithoutAllotment
     */
    public void setOnRequestAllowedWithoutAllotment(boolean onRequestAllowedWithoutAllotment) {
        this.onRequestAllowedWithoutAllotment = onRequestAllowedWithoutAllotment;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelAvailContract)) return false;
        JPSOAP_HotelAvailContract other = (JPSOAP_HotelAvailContract) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.allotments==null && other.getAllotments()==null) || 
             (this.allotments!=null &&
              java.util.Arrays.equals(this.allotments, other.getAllotments()))) &&
            ((this.stopSales==null && other.getStopSales()==null) || 
             (this.stopSales!=null &&
              java.util.Arrays.equals(this.stopSales, other.getStopSales()))) &&
            ((this.releases==null && other.getReleases()==null) || 
             (this.releases!=null &&
              java.util.Arrays.equals(this.releases, other.getReleases()))) &&
            this.onRequestAllowedWithoutAllotment == other.isOnRequestAllowedWithoutAllotment();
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
        if (getAllotments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAllotments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAllotments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStopSales() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStopSales());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStopSales(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReleases() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReleases());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReleases(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isOnRequestAllowedWithoutAllotment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelAvailContract.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailContract"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("onRequestAllowedWithoutAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OnRequestAllowedWithoutAllotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("allotments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Allotments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailAllotment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Allotment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stopSales");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StopSales"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailStopSale"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StopSale"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("releases");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Releases"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailRelease"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Release"));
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
