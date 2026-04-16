/**
 * CruiseDataList.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class CruiseDataList  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseDataRQ cruiseDataRQ;

    public CruiseDataList() {
    }

    public CruiseDataList(
           es.juniper.www.webservice._2007.JP_CruiseDataRQ cruiseDataRQ) {
           this.cruiseDataRQ = cruiseDataRQ;
    }


    /**
     * Gets the cruiseDataRQ value for this CruiseDataList.
     * 
     * @return cruiseDataRQ
     */
    public es.juniper.www.webservice._2007.JP_CruiseDataRQ getCruiseDataRQ() {
        return cruiseDataRQ;
    }


    /**
     * Sets the cruiseDataRQ value for this CruiseDataList.
     * 
     * @param cruiseDataRQ
     */
    public void setCruiseDataRQ(es.juniper.www.webservice._2007.JP_CruiseDataRQ cruiseDataRQ) {
        this.cruiseDataRQ = cruiseDataRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CruiseDataList)) return false;
        CruiseDataList other = (CruiseDataList) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseDataRQ==null && other.getCruiseDataRQ()==null) || 
             (this.cruiseDataRQ!=null &&
              this.cruiseDataRQ.equals(other.getCruiseDataRQ())));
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
        if (getCruiseDataRQ() != null) {
            _hashCode += getCruiseDataRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CruiseDataList.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseDataList"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseDataRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseDataRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDataRQ"));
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
