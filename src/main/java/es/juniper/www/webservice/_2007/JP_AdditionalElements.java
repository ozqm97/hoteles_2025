/**
 * JP_AdditionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_AdditionalElements  implements java.io.Serializable {
    private java.lang.String[] fees;

    private es.juniper.www.webservice._2007.JP_Bag[] bags;

    private es.juniper.www.webservice._2007.JP_CreditCardFee creditCardFee;

    private es.juniper.www.webservice._2007.JP_FlightSupplement[] flightSupplements;

    public JP_AdditionalElements() {
    }

    public JP_AdditionalElements(
           java.lang.String[] fees,
           es.juniper.www.webservice._2007.JP_Bag[] bags,
           es.juniper.www.webservice._2007.JP_CreditCardFee creditCardFee,
           es.juniper.www.webservice._2007.JP_FlightSupplement[] flightSupplements) {
           this.fees = fees;
           this.bags = bags;
           this.creditCardFee = creditCardFee;
           this.flightSupplements = flightSupplements;
    }


    /**
     * Gets the fees value for this JP_AdditionalElements.
     * 
     * @return fees
     */
    public java.lang.String[] getFees() {
        return fees;
    }


    /**
     * Sets the fees value for this JP_AdditionalElements.
     * 
     * @param fees
     */
    public void setFees(java.lang.String[] fees) {
        this.fees = fees;
    }


    /**
     * Gets the bags value for this JP_AdditionalElements.
     * 
     * @return bags
     */
    public es.juniper.www.webservice._2007.JP_Bag[] getBags() {
        return bags;
    }


    /**
     * Sets the bags value for this JP_AdditionalElements.
     * 
     * @param bags
     */
    public void setBags(es.juniper.www.webservice._2007.JP_Bag[] bags) {
        this.bags = bags;
    }


    /**
     * Gets the creditCardFee value for this JP_AdditionalElements.
     * 
     * @return creditCardFee
     */
    public es.juniper.www.webservice._2007.JP_CreditCardFee getCreditCardFee() {
        return creditCardFee;
    }


    /**
     * Sets the creditCardFee value for this JP_AdditionalElements.
     * 
     * @param creditCardFee
     */
    public void setCreditCardFee(es.juniper.www.webservice._2007.JP_CreditCardFee creditCardFee) {
        this.creditCardFee = creditCardFee;
    }


    /**
     * Gets the flightSupplements value for this JP_AdditionalElements.
     * 
     * @return flightSupplements
     */
    public es.juniper.www.webservice._2007.JP_FlightSupplement[] getFlightSupplements() {
        return flightSupplements;
    }


    /**
     * Sets the flightSupplements value for this JP_AdditionalElements.
     * 
     * @param flightSupplements
     */
    public void setFlightSupplements(es.juniper.www.webservice._2007.JP_FlightSupplement[] flightSupplements) {
        this.flightSupplements = flightSupplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_AdditionalElements)) return false;
        JP_AdditionalElements other = (JP_AdditionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.fees==null && other.getFees()==null) || 
             (this.fees!=null &&
              java.util.Arrays.equals(this.fees, other.getFees()))) &&
            ((this.bags==null && other.getBags()==null) || 
             (this.bags!=null &&
              java.util.Arrays.equals(this.bags, other.getBags()))) &&
            ((this.creditCardFee==null && other.getCreditCardFee()==null) || 
             (this.creditCardFee!=null &&
              this.creditCardFee.equals(other.getCreditCardFee()))) &&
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
        if (getFees() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFees());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFees(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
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
        if (getCreditCardFee() != null) {
            _hashCode += getCreditCardFee().hashCode();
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
        new org.apache.axis.description.TypeDesc(JP_AdditionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fees");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fees"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fee"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bags");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Bags"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Bag"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Bag"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creditCardFee");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCardFee"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardFee"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
