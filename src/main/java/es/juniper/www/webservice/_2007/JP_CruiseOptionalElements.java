/**
 * JP_CruiseOptionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseOptionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseSupplement[] cruiseSupplements;

    public JP_CruiseOptionalElements() {
    }

    public JP_CruiseOptionalElements(
           es.juniper.www.webservice._2007.JP_CruiseSupplement[] cruiseSupplements) {
           this.cruiseSupplements = cruiseSupplements;
    }


    /**
     * Gets the cruiseSupplements value for this JP_CruiseOptionalElements.
     * 
     * @return cruiseSupplements
     */
    public es.juniper.www.webservice._2007.JP_CruiseSupplement[] getCruiseSupplements() {
        return cruiseSupplements;
    }


    /**
     * Sets the cruiseSupplements value for this JP_CruiseOptionalElements.
     * 
     * @param cruiseSupplements
     */
    public void setCruiseSupplements(es.juniper.www.webservice._2007.JP_CruiseSupplement[] cruiseSupplements) {
        this.cruiseSupplements = cruiseSupplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseOptionalElements)) return false;
        JP_CruiseOptionalElements other = (JP_CruiseOptionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseSupplements==null && other.getCruiseSupplements()==null) || 
             (this.cruiseSupplements!=null &&
              java.util.Arrays.equals(this.cruiseSupplements, other.getCruiseSupplements())));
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
        if (getCruiseSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruiseSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruiseSupplements(), i);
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
        new org.apache.axis.description.TypeDesc(JP_CruiseOptionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseOptionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplement"));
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
