/**
 * JP_SearchSegmentsRentacar.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsRentacar  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentRentacar searchSegmentRentacar;

    private es.juniper.www.webservice._2007.JP_RentacarSupplier[] rentacarSuppliers;

    private es.juniper.www.webservice._2007.JP_RentacarLocation[] rentacarLocations;

    public JP_SearchSegmentsRentacar() {
    }

    public JP_SearchSegmentsRentacar(
           es.juniper.www.webservice._2007.JP_SearchSegmentRentacar searchSegmentRentacar,
           es.juniper.www.webservice._2007.JP_RentacarSupplier[] rentacarSuppliers,
           es.juniper.www.webservice._2007.JP_RentacarLocation[] rentacarLocations) {
           this.searchSegmentRentacar = searchSegmentRentacar;
           this.rentacarSuppliers = rentacarSuppliers;
           this.rentacarLocations = rentacarLocations;
    }


    /**
     * Gets the searchSegmentRentacar value for this JP_SearchSegmentsRentacar.
     * 
     * @return searchSegmentRentacar
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentRentacar getSearchSegmentRentacar() {
        return searchSegmentRentacar;
    }


    /**
     * Sets the searchSegmentRentacar value for this JP_SearchSegmentsRentacar.
     * 
     * @param searchSegmentRentacar
     */
    public void setSearchSegmentRentacar(es.juniper.www.webservice._2007.JP_SearchSegmentRentacar searchSegmentRentacar) {
        this.searchSegmentRentacar = searchSegmentRentacar;
    }


    /**
     * Gets the rentacarSuppliers value for this JP_SearchSegmentsRentacar.
     * 
     * @return rentacarSuppliers
     */
    public es.juniper.www.webservice._2007.JP_RentacarSupplier[] getRentacarSuppliers() {
        return rentacarSuppliers;
    }


    /**
     * Sets the rentacarSuppliers value for this JP_SearchSegmentsRentacar.
     * 
     * @param rentacarSuppliers
     */
    public void setRentacarSuppliers(es.juniper.www.webservice._2007.JP_RentacarSupplier[] rentacarSuppliers) {
        this.rentacarSuppliers = rentacarSuppliers;
    }


    /**
     * Gets the rentacarLocations value for this JP_SearchSegmentsRentacar.
     * 
     * @return rentacarLocations
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocation[] getRentacarLocations() {
        return rentacarLocations;
    }


    /**
     * Sets the rentacarLocations value for this JP_SearchSegmentsRentacar.
     * 
     * @param rentacarLocations
     */
    public void setRentacarLocations(es.juniper.www.webservice._2007.JP_RentacarLocation[] rentacarLocations) {
        this.rentacarLocations = rentacarLocations;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsRentacar)) return false;
        JP_SearchSegmentsRentacar other = (JP_SearchSegmentsRentacar) obj;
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
              java.util.Arrays.equals(this.rentacarSuppliers, other.getRentacarSuppliers()))) &&
            ((this.rentacarLocations==null && other.getRentacarLocations()==null) || 
             (this.rentacarLocations!=null &&
              java.util.Arrays.equals(this.rentacarLocations, other.getRentacarLocations())));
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
        if (getRentacarLocations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarLocations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarLocations(), i);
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
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsRentacar.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsRentacar"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentRentacar");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentRentacar"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentRentacar"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarLocations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocation"));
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
