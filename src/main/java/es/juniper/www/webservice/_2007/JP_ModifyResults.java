/**
 * JP_ModifyResults.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ModifyResults  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelResultModify hotelModifyResult;

    public JP_ModifyResults() {
    }

    public JP_ModifyResults(
           es.juniper.www.webservice._2007.JP_HotelResultModify hotelModifyResult) {
           this.hotelModifyResult = hotelModifyResult;
    }


    /**
     * Gets the hotelModifyResult value for this JP_ModifyResults.
     * 
     * @return hotelModifyResult
     */
    public es.juniper.www.webservice._2007.JP_HotelResultModify getHotelModifyResult() {
        return hotelModifyResult;
    }


    /**
     * Sets the hotelModifyResult value for this JP_ModifyResults.
     * 
     * @param hotelModifyResult
     */
    public void setHotelModifyResult(es.juniper.www.webservice._2007.JP_HotelResultModify hotelModifyResult) {
        this.hotelModifyResult = hotelModifyResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ModifyResults)) return false;
        JP_ModifyResults other = (JP_ModifyResults) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelModifyResult==null && other.getHotelModifyResult()==null) || 
             (this.hotelModifyResult!=null &&
              this.hotelModifyResult.equals(other.getHotelModifyResult())));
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
        if (getHotelModifyResult() != null) {
            _hashCode += getHotelModifyResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ModifyResults.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModifyResults"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelModifyResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelModifyResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResultModify"));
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
