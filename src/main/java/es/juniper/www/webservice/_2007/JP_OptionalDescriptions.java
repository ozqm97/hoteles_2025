/**
 * JP_OptionalDescriptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_OptionalDescriptions  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_OptionalFaresDescriptions optionalFaresDescription;

    public JP_OptionalDescriptions() {
    }

    public JP_OptionalDescriptions(
           es.juniper.www.webservice._2007.JP_OptionalFaresDescriptions optionalFaresDescription) {
           this.optionalFaresDescription = optionalFaresDescription;
    }


    /**
     * Gets the optionalFaresDescription value for this JP_OptionalDescriptions.
     * 
     * @return optionalFaresDescription
     */
    public es.juniper.www.webservice._2007.JP_OptionalFaresDescriptions getOptionalFaresDescription() {
        return optionalFaresDescription;
    }


    /**
     * Sets the optionalFaresDescription value for this JP_OptionalDescriptions.
     * 
     * @param optionalFaresDescription
     */
    public void setOptionalFaresDescription(es.juniper.www.webservice._2007.JP_OptionalFaresDescriptions optionalFaresDescription) {
        this.optionalFaresDescription = optionalFaresDescription;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_OptionalDescriptions)) return false;
        JP_OptionalDescriptions other = (JP_OptionalDescriptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.optionalFaresDescription==null && other.getOptionalFaresDescription()==null) || 
             (this.optionalFaresDescription!=null &&
              this.optionalFaresDescription.equals(other.getOptionalFaresDescription())));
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
        if (getOptionalFaresDescription() != null) {
            _hashCode += getOptionalFaresDescription().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_OptionalDescriptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalDescriptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalFaresDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalFaresDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalFaresDescriptions"));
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
