/**
 * JP_OptionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_OptionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Bag[] bags;

    private es.juniper.www.webservice._2007.JP_CreditCardFee[] creditCardsFee;

    private es.juniper.www.webservice._2007.JP_FlightSupplement[] flightSupplements;

    public JP_OptionalElements() {
    }

    public JP_OptionalElements(
           es.juniper.www.webservice._2007.JP_Bag[] bags,
           es.juniper.www.webservice._2007.JP_CreditCardFee[] creditCardsFee,
           es.juniper.www.webservice._2007.JP_FlightSupplement[] flightSupplements) {
           this.bags = bags;
           this.creditCardsFee = creditCardsFee;
           this.flightSupplements = flightSupplements;
    }


    /**
     * Gets the bags value for this JP_OptionalElements.
     * 
     * @return bags
     */
    public es.juniper.www.webservice._2007.JP_Bag[] getBags() {
        return bags;
    }


    /**
     * Sets the bags value for this JP_OptionalElements.
     * 
     * @param bags
     */
    public void setBags(es.juniper.www.webservice._2007.JP_Bag[] bags) {
        this.bags = bags;
    }


    /**
     * Gets the creditCardsFee value for this JP_OptionalElements.
     * 
     * @return creditCardsFee
     */
    public es.juniper.www.webservice._2007.JP_CreditCardFee[] getCreditCardsFee() {
        return creditCardsFee;
    }


    /**
     * Sets the creditCardsFee value for this JP_OptionalElements.
     * 
     * @param creditCardsFee
     */
    public void setCreditCardsFee(es.juniper.www.webservice._2007.JP_CreditCardFee[] creditCardsFee) {
        this.creditCardsFee = creditCardsFee;
    }


    /**
     * Gets the flightSupplements value for this JP_OptionalElements.
     * 
     * @return flightSupplements
     */
    public es.juniper.www.webservice._2007.JP_FlightSupplement[] getFlightSupplements() {
        return flightSupplements;
    }


    /**
     * Sets the flightSupplements value for this JP_OptionalElements.
     * 
     * @param flightSupplements
     */
    public void setFlightSupplements(es.juniper.www.webservice._2007.JP_FlightSupplement[] flightSupplements) {
        this.flightSupplements = flightSupplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_OptionalElements)) return false;
        JP_OptionalElements other = (JP_OptionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bags==null && other.getBags()==null) || 
             (this.bags!=null &&
              java.util.Arrays.equals(this.bags, other.getBags()))) &&
            ((this.creditCardsFee==null && other.getCreditCardsFee()==null) || 
             (this.creditCardsFee!=null &&
              java.util.Arrays.equals(this.creditCardsFee, other.getCreditCardsFee()))) &&
            ((this.flightSupplements==null && other.getFlightSupplements()==null) || 
             (this.flightSupplements!=null &&
              java.util.Arrays.equals(this.flightSupplements, other.getFlightSupplements())));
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
        if (getBags() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBags());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBags(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCreditCardsFee() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCreditCardsFee());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCreditCardsFee(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFlightSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFlightSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFlightSupplements(), i);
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
        new org.apache.axis.description.TypeDesc(JP_OptionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bags");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Bags"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Bag"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Bag"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creditCardsFee");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCardsFee"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardFee"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCardFee"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightSupplement"));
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
