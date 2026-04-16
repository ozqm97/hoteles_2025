/**
 * PackageCalendarPrice.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class PackageCalendarPrice  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ packageCalendarPriceRQ;

    public PackageCalendarPrice() {
    }

    public PackageCalendarPrice(
           es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ packageCalendarPriceRQ) {
           this.packageCalendarPriceRQ = packageCalendarPriceRQ;
    }


    /**
     * Gets the packageCalendarPriceRQ value for this PackageCalendarPrice.
     * 
     * @return packageCalendarPriceRQ
     */
    public es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ getPackageCalendarPriceRQ() {
        return packageCalendarPriceRQ;
    }


    /**
     * Sets the packageCalendarPriceRQ value for this PackageCalendarPrice.
     * 
     * @param packageCalendarPriceRQ
     */
    public void setPackageCalendarPriceRQ(es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ packageCalendarPriceRQ) {
        this.packageCalendarPriceRQ = packageCalendarPriceRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PackageCalendarPrice)) return false;
        PackageCalendarPrice other = (PackageCalendarPrice) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageCalendarPriceRQ==null && other.getPackageCalendarPriceRQ()==null) || 
             (this.packageCalendarPriceRQ!=null &&
              this.packageCalendarPriceRQ.equals(other.getPackageCalendarPriceRQ())));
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
        if (getPackageCalendarPriceRQ() != null) {
            _hashCode += getPackageCalendarPriceRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PackageCalendarPrice.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageCalendarPrice"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageCalendarPriceRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceRQ"));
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
