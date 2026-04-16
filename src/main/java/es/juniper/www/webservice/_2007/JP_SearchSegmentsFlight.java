/**
 * JP_SearchSegmentsFlight.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsFlight  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentFlight searchSegmentFlight;

    private es.juniper.www.webservice._2007.JP_FlightSupplier[] flightSuppliers;

    public JP_SearchSegmentsFlight() {
    }

    public JP_SearchSegmentsFlight(
           es.juniper.www.webservice._2007.JP_SearchSegmentFlight searchSegmentFlight,
           es.juniper.www.webservice._2007.JP_FlightSupplier[] flightSuppliers) {
           this.searchSegmentFlight = searchSegmentFlight;
           this.flightSuppliers = flightSuppliers;
    }


    /**
     * Gets the searchSegmentFlight value for this JP_SearchSegmentsFlight.
     * 
     * @return searchSegmentFlight
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentFlight getSearchSegmentFlight() {
        return searchSegmentFlight;
    }


    /**
     * Sets the searchSegmentFlight value for this JP_SearchSegmentsFlight.
     * 
     * @param searchSegmentFlight
     */
    public void setSearchSegmentFlight(es.juniper.www.webservice._2007.JP_SearchSegmentFlight searchSegmentFlight) {
        this.searchSegmentFlight = searchSegmentFlight;
    }


    /**
     * Gets the flightSuppliers value for this JP_SearchSegmentsFlight.
     * 
     * @return flightSuppliers
     */
    public es.juniper.www.webservice._2007.JP_FlightSupplier[] getFlightSuppliers() {
        return flightSuppliers;
    }


    /**
     * Sets the flightSuppliers value for this JP_SearchSegmentsFlight.
     * 
     * @param flightSuppliers
     */
    public void setFlightSuppliers(es.juniper.www.webservice._2007.JP_FlightSupplier[] flightSuppliers) {
        this.flightSuppliers = flightSuppliers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsFlight)) return false;
        JP_SearchSegmentsFlight other = (JP_SearchSegmentsFlight) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentFlight==null && other.getSearchSegmentFlight()==null) || 
             (this.searchSegmentFlight!=null &&
              this.searchSegmentFlight.equals(other.getSearchSegmentFlight()))) &&
            ((this.flightSuppliers==null && other.getFlightSuppliers()==null) || 
             (this.flightSuppliers!=null &&
              java.util.Arrays.equals(this.flightSuppliers, other.getFlightSuppliers())));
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
        if (getSearchSegmentFlight() != null) {
            _hashCode += getSearchSegmentFlight().hashCode();
        }
        if (getFlightSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFlightSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFlightSuppliers(), i);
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
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsFlight.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsFlight"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentFlight");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentFlight"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentFlight"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightSuppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightSuppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightSupplier"));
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
