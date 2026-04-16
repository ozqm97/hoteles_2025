/**
 * JP_CruiseItemStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseItemStaticData  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseItinerary[] cruiseItineraryList;

    private es.juniper.www.webservice._2007.JP_Ship[] cruiseShipList;

    private es.juniper.www.webservice._2007.JP_CruiseData[] cruiseDataList;

    public JP_CruiseItemStaticData() {
    }

    public JP_CruiseItemStaticData(
           es.juniper.www.webservice._2007.JP_CruiseItinerary[] cruiseItineraryList,
           es.juniper.www.webservice._2007.JP_Ship[] cruiseShipList,
           es.juniper.www.webservice._2007.JP_CruiseData[] cruiseDataList) {
           this.cruiseItineraryList = cruiseItineraryList;
           this.cruiseShipList = cruiseShipList;
           this.cruiseDataList = cruiseDataList;
    }


    /**
     * Gets the cruiseItineraryList value for this JP_CruiseItemStaticData.
     * 
     * @return cruiseItineraryList
     */
    public es.juniper.www.webservice._2007.JP_CruiseItinerary[] getCruiseItineraryList() {
        return cruiseItineraryList;
    }


    /**
     * Sets the cruiseItineraryList value for this JP_CruiseItemStaticData.
     * 
     * @param cruiseItineraryList
     */
    public void setCruiseItineraryList(es.juniper.www.webservice._2007.JP_CruiseItinerary[] cruiseItineraryList) {
        this.cruiseItineraryList = cruiseItineraryList;
    }


    /**
     * Gets the cruiseShipList value for this JP_CruiseItemStaticData.
     * 
     * @return cruiseShipList
     */
    public es.juniper.www.webservice._2007.JP_Ship[] getCruiseShipList() {
        return cruiseShipList;
    }


    /**
     * Sets the cruiseShipList value for this JP_CruiseItemStaticData.
     * 
     * @param cruiseShipList
     */
    public void setCruiseShipList(es.juniper.www.webservice._2007.JP_Ship[] cruiseShipList) {
        this.cruiseShipList = cruiseShipList;
    }


    /**
     * Gets the cruiseDataList value for this JP_CruiseItemStaticData.
     * 
     * @return cruiseDataList
     */
    public es.juniper.www.webservice._2007.JP_CruiseData[] getCruiseDataList() {
        return cruiseDataList;
    }


    /**
     * Sets the cruiseDataList value for this JP_CruiseItemStaticData.
     * 
     * @param cruiseDataList
     */
    public void setCruiseDataList(es.juniper.www.webservice._2007.JP_CruiseData[] cruiseDataList) {
        this.cruiseDataList = cruiseDataList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseItemStaticData)) return false;
        JP_CruiseItemStaticData other = (JP_CruiseItemStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseItineraryList==null && other.getCruiseItineraryList()==null) || 
             (this.cruiseItineraryList!=null &&
              java.util.Arrays.equals(this.cruiseItineraryList, other.getCruiseItineraryList()))) &&
            ((this.cruiseShipList==null && other.getCruiseShipList()==null) || 
             (this.cruiseShipList!=null &&
              java.util.Arrays.equals(this.cruiseShipList, other.getCruiseShipList()))) &&
            ((this.cruiseDataList==null && other.getCruiseDataList()==null) || 
             (this.cruiseDataList!=null &&
              java.util.Arrays.equals(this.cruiseDataList, other.getCruiseDataList())));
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
        if (getCruiseItineraryList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruiseItineraryList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruiseItineraryList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCruiseShipList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruiseShipList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruiseShipList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCruiseDataList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruiseDataList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruiseDataList(), i);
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
        new org.apache.axis.description.TypeDesc(JP_CruiseItemStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItemStaticData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseItineraryList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseItineraryList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItinerary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseItinerary"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseShipList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseShipList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ship"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseDataList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseDataList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseData"));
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
