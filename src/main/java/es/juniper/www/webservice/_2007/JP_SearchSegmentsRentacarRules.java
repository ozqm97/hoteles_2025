/**
 * JP_SearchSegmentsRentacarRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsRentacarRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentRentacarRules searchSegmentRentacar;

    private es.juniper.www.webservice._2007.JP_RentacarSupplier[] rentacarSuppliers;

    public JP_SearchSegmentsRentacarRules() {
    }

    public JP_SearchSegmentsRentacarRules(
           es.juniper.www.webservice._2007.JP_SearchSegmentRentacarRules searchSegmentRentacar,
           es.juniper.www.webservice._2007.JP_RentacarSupplier[] rentacarSuppliers) {
           this.searchSegmentRentacar = searchSegmentRentacar;
           this.rentacarSuppliers = rentacarSuppliers;
    }


    /**
     * Gets the searchSegmentRentacar value for this JP_SearchSegmentsRentacarRules.
     * 
     * @return searchSegmentRentacar
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentRentacarRules getSearchSegmentRentacar() {
        return searchSegmentRentacar;
    }


    /**
     * Sets the searchSegmentRentacar value for this JP_SearchSegmentsRentacarRules.
     * 
     * @param searchSegmentRentacar
     */
    public void setSearchSegmentRentacar(es.juniper.www.webservice._2007.JP_SearchSegmentRentacarRules searchSegmentRentacar) {
        this.searchSegmentRentacar = searchSegmentRentacar;
    }


    /**
     * Gets the rentacarSuppliers value for this JP_SearchSegmentsRentacarRules.
     * 
     * @return rentacarSuppliers
     */
    public es.juniper.www.webservice._2007.JP_RentacarSupplier[] getRentacarSuppliers() {
        return rentacarSuppliers;
    }


    /**
     * Sets the rentacarSuppliers value for this JP_SearchSegmentsRentacarRules.
     * 
     * @param rentacarSuppliers
     */
    public void setRentacarSuppliers(es.juniper.www.webservice._2007.JP_RentacarSupplier[] rentacarSuppliers) {
        this.rentacarSuppliers = rentacarSuppliers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsRentacarRules)) return false;
        JP_SearchSegmentsRentacarRules other = (JP_SearchSegmentsRentacarRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentRentacar==null && other.getSearchSegmentRentacar()==null) || 
             (this.searchSegmentRentacar!=null &&
              this.searchSegmentRentacar.equals(other.getSearchSegmentRentacar()))) &&
            ((this.rentacarSuppliers==null && other.getRentacarSuppliers()==null) || 
             (this.rentacarSuppliers!=null &&
              java.util.Arrays.equals(this.rentacarSuppliers, other.getRentacarSuppliers())));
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
        if (getSearchSegmentRentacar() != null) {
            _hashCode += getSearchSegmentRentacar().hashCode();
        }
        if (getRentacarSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarSuppliers(), i);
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
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsRentacarRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsRentacarRules"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentRentacar");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentRentacar"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentRentacarRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarSuppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarSuppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarSupplier"));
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
