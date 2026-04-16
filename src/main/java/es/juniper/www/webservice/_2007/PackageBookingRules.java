/**
 * PackageBookingRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class PackageBookingRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageBookingRulesRQ packageBookingRulesRQ;

    public PackageBookingRules() {
    }

    public PackageBookingRules(
           es.juniper.www.webservice._2007.JP_PackageBookingRulesRQ packageBookingRulesRQ) {
           this.packageBookingRulesRQ = packageBookingRulesRQ;
    }


    /**
     * Gets the packageBookingRulesRQ value for this PackageBookingRules.
     * 
     * @return packageBookingRulesRQ
     */
    public es.juniper.www.webservice._2007.JP_PackageBookingRulesRQ getPackageBookingRulesRQ() {
        return packageBookingRulesRQ;
    }


    /**
     * Sets the packageBookingRulesRQ value for this PackageBookingRules.
     * 
     * @param packageBookingRulesRQ
     */
    public void setPackageBookingRulesRQ(es.juniper.www.webservice._2007.JP_PackageBookingRulesRQ packageBookingRulesRQ) {
        this.packageBookingRulesRQ = packageBookingRulesRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PackageBookingRules)) return false;
        PackageBookingRules other = (PackageBookingRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageBookingRulesRQ==null && other.getPackageBookingRulesRQ()==null) || 
             (this.packageBookingRulesRQ!=null &&
              this.packageBookingRulesRQ.equals(other.getPackageBookingRulesRQ())));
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
        if (getPackageBookingRulesRQ() != null) {
            _hashCode += getPackageBookingRulesRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PackageBookingRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageBookingRules"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageBookingRulesRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageBookingRulesRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingRulesRQ"));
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
