/**
 * JP_PackageRequiredFields.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageRequiredFields  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageBooking packageBooking;

    public JP_PackageRequiredFields() {
    }

    public JP_PackageRequiredFields(
           es.juniper.www.webservice._2007.JP_PackageBooking packageBooking) {
           this.packageBooking = packageBooking;
    }


    /**
     * Gets the packageBooking value for this JP_PackageRequiredFields.
     * 
     * @return packageBooking
     */
    public es.juniper.www.webservice._2007.JP_PackageBooking getPackageBooking() {
        return packageBooking;
    }


    /**
     * Sets the packageBooking value for this JP_PackageRequiredFields.
     * 
     * @param packageBooking
     */
    public void setPackageBooking(es.juniper.www.webservice._2007.JP_PackageBooking packageBooking) {
        this.packageBooking = packageBooking;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageRequiredFields)) return false;
        JP_PackageRequiredFields other = (JP_PackageRequiredFields) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageBooking==null && other.getPackageBooking()==null) || 
             (this.packageBooking!=null &&
              this.packageBooking.equals(other.getPackageBooking())));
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
        if (getPackageBooking() != null) {
            _hashCode += getPackageBooking().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageRequiredFields.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageRequiredFields"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageBooking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageBooking"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBooking"));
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
