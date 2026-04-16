/**
 * JP_RentacarBookingRulesRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarBookingRulesRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarRequestBookingRulesOption rentacarOption;

    private es.juniper.www.webservice._2007.JP_SearchSegmentsRentacarRules searchSegmentsRentacar;

    public JP_RentacarBookingRulesRequest() {
    }

    public JP_RentacarBookingRulesRequest(
           es.juniper.www.webservice._2007.JP_RentacarRequestBookingRulesOption rentacarOption,
           es.juniper.www.webservice._2007.JP_SearchSegmentsRentacarRules searchSegmentsRentacar) {
           this.rentacarOption = rentacarOption;
           this.searchSegmentsRentacar = searchSegmentsRentacar;
    }


    /**
     * Gets the rentacarOption value for this JP_RentacarBookingRulesRequest.
     * 
     * @return rentacarOption
     */
    public es.juniper.www.webservice._2007.JP_RentacarRequestBookingRulesOption getRentacarOption() {
        return rentacarOption;
    }


    /**
     * Sets the rentacarOption value for this JP_RentacarBookingRulesRequest.
     * 
     * @param rentacarOption
     */
    public void setRentacarOption(es.juniper.www.webservice._2007.JP_RentacarRequestBookingRulesOption rentacarOption) {
        this.rentacarOption = rentacarOption;
    }


    /**
     * Gets the searchSegmentsRentacar value for this JP_RentacarBookingRulesRequest.
     * 
     * @return searchSegmentsRentacar
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsRentacarRules getSearchSegmentsRentacar() {
        return searchSegmentsRentacar;
    }


    /**
     * Sets the searchSegmentsRentacar value for this JP_RentacarBookingRulesRequest.
     * 
     * @param searchSegmentsRentacar
     */
    public void setSearchSegmentsRentacar(es.juniper.www.webservice._2007.JP_SearchSegmentsRentacarRules searchSegmentsRentacar) {
        this.searchSegmentsRentacar = searchSegmentsRentacar;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarBookingRulesRequest)) return false;
        JP_RentacarBookingRulesRequest other = (JP_RentacarBookingRulesRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarOption==null && other.getRentacarOption()==null) || 
             (this.rentacarOption!=null &&
              this.rentacarOption.equals(other.getRentacarOption()))) &&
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
        if (getRentacarOption() != null) {
            _hashCode += getRentacarOption().hashCode();
        }
        if (getSearchSegmentsRentacar() != null) {
            _hashCode += getSearchSegmentsRentacar().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarBookingRulesRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRequestBookingRulesOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsRentacar");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsRentacar"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsRentacarRules"));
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
