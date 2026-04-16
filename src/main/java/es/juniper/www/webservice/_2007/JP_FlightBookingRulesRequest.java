/**
 * JP_FlightBookingRulesRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightBookingRulesRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FlightOptionRequest flightOption;

    private es.juniper.www.webservice._2007.JP_SearchSegmentsFlight searchSegmentsFlight;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    public JP_FlightBookingRulesRequest() {
    }

    public JP_FlightBookingRulesRequest(
           es.juniper.www.webservice._2007.JP_FlightOptionRequest flightOption,
           es.juniper.www.webservice._2007.JP_SearchSegmentsFlight searchSegmentsFlight,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
           this.flightOption = flightOption;
           this.searchSegmentsFlight = searchSegmentsFlight;
           this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the flightOption value for this JP_FlightBookingRulesRequest.
     * 
     * @return flightOption
     */
    public es.juniper.www.webservice._2007.JP_FlightOptionRequest getFlightOption() {
        return flightOption;
    }


    /**
     * Sets the flightOption value for this JP_FlightBookingRulesRequest.
     * 
     * @param flightOption
     */
    public void setFlightOption(es.juniper.www.webservice._2007.JP_FlightOptionRequest flightOption) {
        this.flightOption = flightOption;
    }


    /**
     * Gets the searchSegmentsFlight value for this JP_FlightBookingRulesRequest.
     * 
     * @return searchSegmentsFlight
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsFlight getSearchSegmentsFlight() {
        return searchSegmentsFlight;
    }


    /**
     * Sets the searchSegmentsFlight value for this JP_FlightBookingRulesRequest.
     * 
     * @param searchSegmentsFlight
     */
    public void setSearchSegmentsFlight(es.juniper.www.webservice._2007.JP_SearchSegmentsFlight searchSegmentsFlight) {
        this.searchSegmentsFlight = searchSegmentsFlight;
    }


    /**
     * Gets the relPaxesDist value for this JP_FlightBookingRulesRequest.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_FlightBookingRulesRequest.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightBookingRulesRequest)) return false;
        JP_FlightBookingRulesRequest other = (JP_FlightBookingRulesRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.flightOption==null && other.getFlightOption()==null) || 
             (this.flightOption!=null &&
              this.flightOption.equals(other.getFlightOption()))) &&
            ((this.searchSegmentsFlight==null && other.getSearchSegmentsFlight()==null) || 
             (this.searchSegmentsFlight!=null &&
              this.searchSegmentsFlight.equals(other.getSearchSegmentsFlight()))) &&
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
        if (getFlightOption() != null) {
            _hashCode += getFlightOption().hashCode();
        }
        if (getSearchSegmentsFlight() != null) {
            _hashCode += getSearchSegmentsFlight().hashCode();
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
        new org.apache.axis.description.TypeDesc(JP_FlightBookingRulesRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightOptionRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsFlight");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsFlight"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsFlight"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist"));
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
