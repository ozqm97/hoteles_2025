/**
 * JP_CruiseRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseSearch cruiseSearch;

    private es.juniper.www.webservice._2007.JP_SearchSegmentsCruise searchSegmentsCruise;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    public JP_CruiseRequest() {
    }

    public JP_CruiseRequest(
           es.juniper.www.webservice._2007.JP_CruiseSearch cruiseSearch,
           es.juniper.www.webservice._2007.JP_SearchSegmentsCruise searchSegmentsCruise,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
           this.cruiseSearch = cruiseSearch;
           this.searchSegmentsCruise = searchSegmentsCruise;
           this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the cruiseSearch value for this JP_CruiseRequest.
     * 
     * @return cruiseSearch
     */
    public es.juniper.www.webservice._2007.JP_CruiseSearch getCruiseSearch() {
        return cruiseSearch;
    }


    /**
     * Sets the cruiseSearch value for this JP_CruiseRequest.
     * 
     * @param cruiseSearch
     */
    public void setCruiseSearch(es.juniper.www.webservice._2007.JP_CruiseSearch cruiseSearch) {
        this.cruiseSearch = cruiseSearch;
    }


    /**
     * Gets the searchSegmentsCruise value for this JP_CruiseRequest.
     * 
     * @return searchSegmentsCruise
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsCruise getSearchSegmentsCruise() {
        return searchSegmentsCruise;
    }


    /**
     * Sets the searchSegmentsCruise value for this JP_CruiseRequest.
     * 
     * @param searchSegmentsCruise
     */
    public void setSearchSegmentsCruise(es.juniper.www.webservice._2007.JP_SearchSegmentsCruise searchSegmentsCruise) {
        this.searchSegmentsCruise = searchSegmentsCruise;
    }


    /**
     * Gets the relPaxesDist value for this JP_CruiseRequest.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_CruiseRequest.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseRequest)) return false;
        JP_CruiseRequest other = (JP_CruiseRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseSearch==null && other.getCruiseSearch()==null) || 
             (this.cruiseSearch!=null &&
              this.cruiseSearch.equals(other.getCruiseSearch()))) &&
            ((this.searchSegmentsCruise==null && other.getSearchSegmentsCruise()==null) || 
             (this.searchSegmentsCruise!=null &&
              this.searchSegmentsCruise.equals(other.getSearchSegmentsCruise()))) &&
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
        if (getCruiseSearch() != null) {
            _hashCode += getCruiseSearch().hashCode();
        }
        if (getSearchSegmentsCruise() != null) {
            _hashCode += getSearchSegmentsCruise().hashCode();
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
        new org.apache.axis.description.TypeDesc(JP_CruiseRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseSearch");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSearch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSearch"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsCruise");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsCruise"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsCruise"));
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
