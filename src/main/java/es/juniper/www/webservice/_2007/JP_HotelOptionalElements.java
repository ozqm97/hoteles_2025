/**
 * JP_HotelOptionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelOptionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Comment[] comments;

    private es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelSupplements;

    private es.juniper.www.webservice._2007.JP_HotelPreference[] preferences;

    private es.juniper.www.webservice._2007.JP_CreditCard[] allowedCreditCards;

    public JP_HotelOptionalElements() {
    }

    public JP_HotelOptionalElements(
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelSupplements,
           es.juniper.www.webservice._2007.JP_HotelPreference[] preferences,
           es.juniper.www.webservice._2007.JP_CreditCard[] allowedCreditCards) {
           this.comments = comments;
           this.hotelSupplements = hotelSupplements;
           this.preferences = preferences;
           this.allowedCreditCards = allowedCreditCards;
    }


    /**
     * Gets the comments value for this JP_HotelOptionalElements.
     * 
     * @return comments
     */
    public es.juniper.www.webservice._2007.JP_Comment[] getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this JP_HotelOptionalElements.
     * 
     * @param comments
     */
    public void setComments(es.juniper.www.webservice._2007.JP_Comment[] comments) {
        this.comments = comments;
    }


    /**
     * Gets the hotelSupplements value for this JP_HotelOptionalElements.
     * 
     * @return hotelSupplements
     */
    public es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] getHotelSupplements() {
        return hotelSupplements;
    }


    /**
     * Sets the hotelSupplements value for this JP_HotelOptionalElements.
     * 
     * @param hotelSupplements
     */
    public void setHotelSupplements(es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelSupplements) {
        this.hotelSupplements = hotelSupplements;
    }


    /**
     * Gets the preferences value for this JP_HotelOptionalElements.
     * 
     * @return preferences
     */
    public es.juniper.www.webservice._2007.JP_HotelPreference[] getPreferences() {
        return preferences;
    }


    /**
     * Sets the preferences value for this JP_HotelOptionalElements.
     * 
     * @param preferences
     */
    public void setPreferences(es.juniper.www.webservice._2007.JP_HotelPreference[] preferences) {
        this.preferences = preferences;
    }


    /**
     * Gets the allowedCreditCards value for this JP_HotelOptionalElements.
     * 
     * @return allowedCreditCards
     */
    public es.juniper.www.webservice._2007.JP_CreditCard[] getAllowedCreditCards() {
        return allowedCreditCards;
    }


    /**
     * Sets the allowedCreditCards value for this JP_HotelOptionalElements.
     * 
     * @param allowedCreditCards
     */
    public void setAllowedCreditCards(es.juniper.www.webservice._2007.JP_CreditCard[] allowedCreditCards) {
        this.allowedCreditCards = allowedCreditCards;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelOptionalElements)) return false;
        JP_HotelOptionalElements other = (JP_HotelOptionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              java.util.Arrays.equals(this.comments, other.getComments()))) &&
            ((this.hotelSupplements==null && other.getHotelSupplements()==null) || 
             (this.hotelSupplements!=null &&
              java.util.Arrays.equals(this.hotelSupplements, other.getHotelSupplements()))) &&
            ((this.preferences==null && other.getPreferences()==null) || 
             (this.preferences!=null &&
              java.util.Arrays.equals(this.preferences, other.getPreferences()))) &&
            ((this.allowedCreditCards==null && other.getAllowedCreditCards()==null) || 
             (this.allowedCreditCards!=null &&
              java.util.Arrays.equals(this.allowedCreditCards, other.getAllowedCreditCards())));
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
        if (getComments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getComments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getComments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelSupplements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPreferences() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPreferences());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPreferences(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAllowedCreditCards() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAllowedCreditCards());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAllowedCreditCards(), i);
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
        new org.apache.axis.description.TypeDesc(JP_HotelOptionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Comment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelSupplement"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("preferences");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Preferences"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPreference"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Preference"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("allowedCreditCards");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AllowedCreditCards"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCard"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCard"));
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
