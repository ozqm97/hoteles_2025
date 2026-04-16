/**
 * JP_CruiseElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseElement cruiseElement;

    public JP_CruiseElements() {
    }

    public JP_CruiseElements(
           es.juniper.www.webservice._2007.JP_CruiseElement cruiseElement) {
           this.cruiseElement = cruiseElement;
    }


    /**
     * Gets the cruiseElement value for this JP_CruiseElements.
     * 
     * @return cruiseElement
     */
    public es.juniper.www.webservice._2007.JP_CruiseElement getCruiseElement() {
        return cruiseElement;
    }


    /**
     * Sets the cruiseElement value for this JP_CruiseElements.
     * 
     * @param cruiseElement
     */
    public void setCruiseElement(es.juniper.www.webservice._2007.JP_CruiseElement cruiseElement) {
        this.cruiseElement = cruiseElement;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseElements)) return false;
        JP_CruiseElements other = (JP_CruiseElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseElement==null && other.getCruiseElement()==null) || 
             (this.cruiseElement!=null &&
              this.cruiseElement.equals(other.getCruiseElement())));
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
        if (getCruiseElement() != null) {
            _hashCode += getCruiseElement().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseElement");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseElement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseElement"));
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
