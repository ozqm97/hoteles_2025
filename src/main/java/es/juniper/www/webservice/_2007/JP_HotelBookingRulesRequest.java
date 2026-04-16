/**
 * JP_HotelBookingRulesRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelBookingRulesRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelOptionRequest hotelOption;

    private es.juniper.www.webservice._2007.JP_SearchSegmentsHotels searchSegmentsHotels;

    private es.juniper.www.webservice._2007.JP_HotelRelPaxDist[] relPaxesDist;

    public JP_HotelBookingRulesRequest() {
    }

    public JP_HotelBookingRulesRequest(
           es.juniper.www.webservice._2007.JP_HotelOptionRequest hotelOption,
           es.juniper.www.webservice._2007.JP_SearchSegmentsHotels searchSegmentsHotels,
           es.juniper.www.webservice._2007.JP_HotelRelPaxDist[] relPaxesDist) {
           this.hotelOption = hotelOption;
           this.searchSegmentsHotels = searchSegmentsHotels;
           this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the hotelOption value for this JP_HotelBookingRulesRequest.
     * 
     * @return hotelOption
     */
    public es.juniper.www.webservice._2007.JP_HotelOptionRequest getHotelOption() {
        return hotelOption;
    }


    /**
     * Sets the hotelOption value for this JP_HotelBookingRulesRequest.
     * 
     * @param hotelOption
     */
    public void setHotelOption(es.juniper.www.webservice._2007.JP_HotelOptionRequest hotelOption) {
        this.hotelOption = hotelOption;
    }


    /**
     * Gets the searchSegmentsHotels value for this JP_HotelBookingRulesRequest.
     * 
     * @return searchSegmentsHotels
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsHotels getSearchSegmentsHotels() {
        return searchSegmentsHotels;
    }


    /**
     * Sets the searchSegmentsHotels value for this JP_HotelBookingRulesRequest.
     * 
     * @param searchSegmentsHotels
     */
    public void setSearchSegmentsHotels(es.juniper.www.webservice._2007.JP_SearchSegmentsHotels searchSegmentsHotels) {
        this.searchSegmentsHotels = searchSegmentsHotels;
    }


    /**
     * Gets the relPaxesDist value for this JP_HotelBookingRulesRequest.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_HotelRelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_HotelBookingRulesRequest.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_HotelRelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelBookingRulesRequest)) return false;
        JP_HotelBookingRulesRequest other = (JP_HotelBookingRulesRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelOption==null && other.getHotelOption()==null) || 
             (this.hotelOption!=null &&
              this.hotelOption.equals(other.getHotelOption()))) &&
            ((this.searchSegmentsHotels==null && other.getSearchSegmentsHotels()==null) || 
             (this.searchSegmentsHotels!=null &&
              this.searchSegmentsHotels.equals(other.getSearchSegmentsHotels()))) &&
            ((this.relPaxesDist==null && other.getRelPaxesDist()==null) || 
             (this.relPaxesDist!=null &&
              java.util.Arrays.equals(this.relPaxesDist, other.getRelPaxesDist())));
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
        if (getHotelOption() != null) {
            _hashCode += getHotelOption().hashCode();
        }
        if (getSearchSegmentsHotels() != null) {
            _hashCode += getSearchSegmentsHotels().hashCode();
        }
        if (getRelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxesDist(), i);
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
        new org.apache.axis.description.TypeDesc(JP_HotelBookingRulesRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingRulesRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsHotels");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsHotels"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsHotels"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist"));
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
