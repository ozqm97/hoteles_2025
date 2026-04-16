/**
 * PackageChangeProduct.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class PackageChangeProduct  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageChangeProductRQ packageChangeProductRQ;

    public PackageChangeProduct() {
    }

    public PackageChangeProduct(
           es.juniper.www.webservice._2007.JP_PackageChangeProductRQ packageChangeProductRQ) {
           this.packageChangeProductRQ = packageChangeProductRQ;
    }


    /**
     * Gets the packageChangeProductRQ value for this PackageChangeProduct.
     * 
     * @return packageChangeProductRQ
     */
    public es.juniper.www.webservice._2007.JP_PackageChangeProductRQ getPackageChangeProductRQ() {
        return packageChangeProductRQ;
    }


    /**
     * Sets the packageChangeProductRQ value for this PackageChangeProduct.
     * 
     * @param packageChangeProductRQ
     */
    public void setPackageChangeProductRQ(es.juniper.www.webservice._2007.JP_PackageChangeProductRQ packageChangeProductRQ) {
        this.packageChangeProductRQ = packageChangeProductRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PackageChangeProduct)) return false;
        PackageChangeProduct other = (PackageChangeProduct) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageChangeProductRQ==null && other.getPackageChangeProductRQ()==null) || 
             (this.packageChangeProductRQ!=null &&
              this.packageChangeProductRQ.equals(other.getPackageChangeProductRQ())));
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
        if (getPackageChangeProductRQ() != null) {
            _hashCode += getPackageChangeProductRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PackageChangeProduct.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageChangeProduct"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageChangeProductRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageChangeProductRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageChangeProductRQ"));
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
