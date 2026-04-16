/**
 * JP_PackageChangeProductRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageChangeProductRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageOptionChangeProduct packageOption;

    public JP_PackageChangeProductRequest() {
    }

    public JP_PackageChangeProductRequest(
           es.juniper.www.webservice._2007.JP_PackageOptionChangeProduct packageOption) {
           this.packageOption = packageOption;
    }


    /**
     * Gets the packageOption value for this JP_PackageChangeProductRequest.
     * 
     * @return packageOption
     */
    public es.juniper.www.webservice._2007.JP_PackageOptionChangeProduct getPackageOption() {
        return packageOption;
    }


    /**
     * Sets the packageOption value for this JP_PackageChangeProductRequest.
     * 
     * @param packageOption
     */
    public void setPackageOption(es.juniper.www.webservice._2007.JP_PackageOptionChangeProduct packageOption) {
        this.packageOption = packageOption;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageChangeProductRequest)) return false;
        JP_PackageChangeProductRequest other = (JP_PackageChangeProductRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageOption==null && other.getPackageOption()==null) || 
             (this.packageOption!=null &&
              this.packageOption.equals(other.getPackageOption())));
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
        if (getPackageOption() != null) {
            _hashCode += getPackageOption().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageChangeProductRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageChangeProductRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageOptionChangeProduct"));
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
