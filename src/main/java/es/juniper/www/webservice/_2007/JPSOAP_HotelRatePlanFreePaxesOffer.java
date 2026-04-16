/**
 * JPSOAP_HotelRatePlanFreePaxesOffer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanFreePaxesOffer  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_Order[] adultAdditionals;

    private es.juniper.www.webservice._2007.JPSOAP_Order[] childrenA;

    private es.juniper.www.webservice._2007.JPSOAP_Order[] childrenB;

    public JPSOAP_HotelRatePlanFreePaxesOffer() {
    }

    public JPSOAP_HotelRatePlanFreePaxesOffer(
           es.juniper.www.webservice._2007.JPSOAP_Order[] adultAdditionals,
           es.juniper.www.webservice._2007.JPSOAP_Order[] childrenA,
           es.juniper.www.webservice._2007.JPSOAP_Order[] childrenB) {
           this.adultAdditionals = adultAdditionals;
           this.childrenA = childrenA;
           this.childrenB = childrenB;
    }


    /**
     * Gets the adultAdditionals value for this JPSOAP_HotelRatePlanFreePaxesOffer.
     * 
     * @return adultAdditionals
     */
    public es.juniper.www.webservice._2007.JPSOAP_Order[] getAdultAdditionals() {
        return adultAdditionals;
    }


    /**
     * Sets the adultAdditionals value for this JPSOAP_HotelRatePlanFreePaxesOffer.
     * 
     * @param adultAdditionals
     */
    public void setAdultAdditionals(es.juniper.www.webservice._2007.JPSOAP_Order[] adultAdditionals) {
        this.adultAdditionals = adultAdditionals;
    }


    /**
     * Gets the childrenA value for this JPSOAP_HotelRatePlanFreePaxesOffer.
     * 
     * @return childrenA
     */
    public es.juniper.www.webservice._2007.JPSOAP_Order[] getChildrenA() {
        return childrenA;
    }


    /**
     * Sets the childrenA value for this JPSOAP_HotelRatePlanFreePaxesOffer.
     * 
     * @param childrenA
     */
    public void setChildrenA(es.juniper.www.webservice._2007.JPSOAP_Order[] childrenA) {
        this.childrenA = childrenA;
    }


    /**
     * Gets the childrenB value for this JPSOAP_HotelRatePlanFreePaxesOffer.
     * 
     * @return childrenB
     */
    public es.juniper.www.webservice._2007.JPSOAP_Order[] getChildrenB() {
        return childrenB;
    }


    /**
     * Sets the childrenB value for this JPSOAP_HotelRatePlanFreePaxesOffer.
     * 
     * @param childrenB
     */
    public void setChildrenB(es.juniper.www.webservice._2007.JPSOAP_Order[] childrenB) {
        this.childrenB = childrenB;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanFreePaxesOffer)) return false;
        JPSOAP_HotelRatePlanFreePaxesOffer other = (JPSOAP_HotelRatePlanFreePaxesOffer) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.adultAdditionals==null && other.getAdultAdditionals()==null) || 
             (this.adultAdditionals!=null &&
              java.util.Arrays.equals(this.adultAdditionals, other.getAdultAdditionals()))) &&
            ((this.childrenA==null && other.getChildrenA()==null) || 
             (this.childrenA!=null &&
              java.util.Arrays.equals(this.childrenA, other.getChildrenA()))) &&
            ((this.childrenB==null && other.getChildrenB()==null) || 
             (this.childrenB!=null &&
              java.util.Arrays.equals(this.childrenB, other.getChildrenB())));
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
        if (getAdultAdditionals() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdultAdditionals());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdultAdditionals(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChildrenA() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChildrenA());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChildrenA(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChildrenB() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChildrenB());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChildrenB(), i);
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
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanFreePaxesOffer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanFreePaxesOffer"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultAdditionals");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditionals"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Order"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Order"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildA"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenB");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenB"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Order"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildA"));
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
