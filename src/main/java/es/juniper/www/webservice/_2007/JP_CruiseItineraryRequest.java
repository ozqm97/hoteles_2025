/**
 * JP_CruiseItineraryRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseItineraryRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentsItinerary searchSegmentsItinerary;

    public JP_CruiseItineraryRequest() {
    }

    public JP_CruiseItineraryRequest(
           es.juniper.www.webservice._2007.JP_SearchSegmentsItinerary searchSegmentsItinerary) {
           this.searchSegmentsItinerary = searchSegmentsItinerary;
    }


    /**
     * Gets the searchSegmentsItinerary value for this JP_CruiseItineraryRequest.
     * 
     * @return searchSegmentsItinerary
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsItinerary getSearchSegmentsItinerary() {
        return searchSegmentsItinerary;
    }


    /**
     * Sets the searchSegmentsItinerary value for this JP_CruiseItineraryRequest.
     * 
     * @param searchSegmentsItinerary
     */
    public void setSearchSegmentsItinerary(es.juniper.www.webservice._2007.JP_SearchSegmentsItinerary searchSegmentsItinerary) {
        this.searchSegmentsItinerary = searchSegmentsItinerary;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseItineraryRequest)) return false;
        JP_CruiseItineraryRequest other = (JP_CruiseItineraryRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentsItinerary==null && other.getSearchSegmentsItinerary()==null) || 
             (this.searchSegmentsItinerary!=null &&
              this.searchSegmentsItinerary.equals(other.getSearchSegmentsItinerary())));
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
        if (getSearchSegmentsItinerary() != null) {
            _hashCode += getSearchSegmentsItinerary().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseItineraryRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItineraryRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsItinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsItinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsItinerary"));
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
