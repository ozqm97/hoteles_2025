/**
 * JP_CruiseDataRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseDataRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentShip searchSegmentData;

    private boolean includeShipInfo;

    private java.lang.String selectionCode;  // attribute

    public JP_CruiseDataRequest() {
    }

    public JP_CruiseDataRequest(
           es.juniper.www.webservice._2007.JP_SearchSegmentShip searchSegmentData,
           boolean includeShipInfo,
           java.lang.String selectionCode) {
           this.searchSegmentData = searchSegmentData;
           this.includeShipInfo = includeShipInfo;
           this.selectionCode = selectionCode;
    }


    /**
     * Gets the searchSegmentData value for this JP_CruiseDataRequest.
     * 
     * @return searchSegmentData
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentShip getSearchSegmentData() {
        return searchSegmentData;
    }


    /**
     * Sets the searchSegmentData value for this JP_CruiseDataRequest.
     * 
     * @param searchSegmentData
     */
    public void setSearchSegmentData(es.juniper.www.webservice._2007.JP_SearchSegmentShip searchSegmentData) {
        this.searchSegmentData = searchSegmentData;
    }


    /**
     * Gets the includeShipInfo value for this JP_CruiseDataRequest.
     * 
     * @return includeShipInfo
     */
    public boolean isIncludeShipInfo() {
        return includeShipInfo;
    }


    /**
     * Sets the includeShipInfo value for this JP_CruiseDataRequest.
     * 
     * @param includeShipInfo
     */
    public void setIncludeShipInfo(boolean includeShipInfo) {
        this.includeShipInfo = includeShipInfo;
    }


    /**
     * Gets the selectionCode value for this JP_CruiseDataRequest.
     * 
     * @return selectionCode
     */
    public java.lang.String getSelectionCode() {
        return selectionCode;
    }


    /**
     * Sets the selectionCode value for this JP_CruiseDataRequest.
     * 
     * @param selectionCode
     */
    public void setSelectionCode(java.lang.String selectionCode) {
        this.selectionCode = selectionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseDataRequest)) return false;
        JP_CruiseDataRequest other = (JP_CruiseDataRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentData==null && other.getSearchSegmentData()==null) || 
             (this.searchSegmentData!=null &&
              this.searchSegmentData.equals(other.getSearchSegmentData()))) &&
            this.includeShipInfo == other.isIncludeShipInfo() &&
            ((this.selectionCode==null && other.getSelectionCode()==null) || 
             (this.selectionCode!=null &&
              this.selectionCode.equals(other.getSelectionCode())));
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
        if (getSearchSegmentData() != null) {
            _hashCode += getSearchSegmentData().hashCode();
        }
        _hashCode += (isIncludeShipInfo() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getSelectionCode() != null) {
            _hashCode += getSelectionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseDataRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDataRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("selectionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SelectionCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentShip"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includeShipInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "IncludeShipInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
