/**
 * JP_PackageAdditionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageAdditionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PackageAdditionalElement[] packageSupplements;

    public JP_PackageAdditionalElements() {
    }

    public JP_PackageAdditionalElements(
           es.juniper.www.webservice._2007.JP_PackageAdditionalElement[] packageSupplements) {
           this.packageSupplements = packageSupplements;
    }


    /**
     * Gets the packageSupplements value for this JP_PackageAdditionalElements.
     * 
     * @return packageSupplements
     */
    public es.juniper.www.webservice._2007.JP_PackageAdditionalElement[] getPackageSupplements() {
        return packageSupplements;
    }


    /**
     * Sets the packageSupplements value for this JP_PackageAdditionalElements.
     * 
     * @param packageSupplements
     */
    public void setPackageSupplements(es.juniper.www.webservice._2007.JP_PackageAdditionalElement[] packageSupplements) {
        this.packageSupplements = packageSupplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageAdditionalElements)) return false;
        JP_PackageAdditionalElements other = (JP_PackageAdditionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageSupplements==null && other.getPackageSupplements()==null) || 
             (this.packageSupplements!=null &&
              java.util.Arrays.equals(this.packageSupplements, other.getPackageSupplements())));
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
        if (getPackageSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackageSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackageSupplements(), i);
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
        new org.apache.axis.description.TypeDesc(JP_PackageAdditionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSupplement"));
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
