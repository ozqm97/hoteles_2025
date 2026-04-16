/**
 * JP_RentacarRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentsRentacar searchSegmentsRentacar;

    public JP_RentacarRequest() {
    }

    public JP_RentacarRequest(
           es.juniper.www.webservice._2007.JP_SearchSegmentsRentacar searchSegmentsRentacar) {
           this.searchSegmentsRentacar = searchSegmentsRentacar;
    }


    /**
     * Gets the searchSegmentsRentacar value for this JP_RentacarRequest.
     * 
     * @return searchSegmentsRentacar
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsRentacar getSearchSegmentsRentacar() {
        return searchSegmentsRentacar;
    }


    /**
     * Sets the searchSegmentsRentacar value for this JP_RentacarRequest.
     * 
     * @param searchSegmentsRentacar
     */
    public void setSearchSegmentsRentacar(es.juniper.www.webservice._2007.JP_SearchSegmentsRentacar searchSegmentsRentacar) {
        this.searchSegmentsRentacar = searchSegmentsRentacar;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarRequest)) return false;
        JP_RentacarRequest other = (JP_RentacarRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentsRentacar==null && other.getSearchSegmentsRentacar()==null) || 
             (this.searchSegmentsRentacar!=null &&
              this.searchSegmentsRentacar.equals(other.getSearchSegmentsRentacar())));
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
        if (getSearchSegmentsRentacar() != null) {
            _hashCode += getSearchSegmentsRentacar().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsRentacar");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsRentacar"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsRentacar"));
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
