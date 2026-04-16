/**
 * JP_CancelInformation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CancelInformation  implements java.io.Serializable {
    private java.lang.String bookingCodeState;

    private java.math.BigDecimal bookingCancelCost;

    private java.lang.String bookingCancelCostCurrency;

    public JP_CancelInformation() {
    }

    public JP_CancelInformation(
           java.lang.String bookingCodeState,
           java.math.BigDecimal bookingCancelCost,
           java.lang.String bookingCancelCostCurrency) {
           this.bookingCodeState = bookingCodeState;
           this.bookingCancelCost = bookingCancelCost;
           this.bookingCancelCostCurrency = bookingCancelCostCurrency;
    }


    /**
     * Gets the bookingCodeState value for this JP_CancelInformation.
     * 
     * @return bookingCodeState
     */
    public java.lang.String getBookingCodeState() {
        return bookingCodeState;
    }


    /**
     * Sets the bookingCodeState value for this JP_CancelInformation.
     * 
     * @param bookingCodeState
     */
    public void setBookingCodeState(java.lang.String bookingCodeState) {
        this.bookingCodeState = bookingCodeState;
    }


    /**
     * Gets the bookingCancelCost value for this JP_CancelInformation.
     * 
     * @return bookingCancelCost
     */
    public java.math.BigDecimal getBookingCancelCost() {
        return bookingCancelCost;
    }


    /**
     * Sets the bookingCancelCost value for this JP_CancelInformation.
     * 
     * @param bookingCancelCost
     */
    public void setBookingCancelCost(java.math.BigDecimal bookingCancelCost) {
        this.bookingCancelCost = bookingCancelCost;
    }


    /**
     * Gets the bookingCancelCostCurrency value for this JP_CancelInformation.
     * 
     * @return bookingCancelCostCurrency
     */
    public java.lang.String getBookingCancelCostCurrency() {
        return bookingCancelCostCurrency;
    }


    /**
     * Sets the bookingCancelCostCurrency value for this JP_CancelInformation.
     * 
     * @param bookingCancelCostCurrency
     */
    public void setBookingCancelCostCurrency(java.lang.String bookingCancelCostCurrency) {
        this.bookingCancelCostCurrency = bookingCancelCostCurrency;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CancelInformation)) return false;
        JP_CancelInformation other = (JP_CancelInformation) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bookingCodeState==null && other.getBookingCodeState()==null) || 
             (this.bookingCodeState!=null &&
              this.bookingCodeState.equals(other.getBookingCodeState()))) &&
            ((this.bookingCancelCost==null && other.getBookingCancelCost()==null) || 
             (this.bookingCancelCost!=null &&
              this.bookingCancelCost.equals(other.getBookingCancelCost()))) &&
            ((this.bookingCancelCostCurrency==null && other.getBookingCancelCostCurrency()==null) || 
             (this.bookingCancelCostCurrency!=null &&
              this.bookingCancelCostCurrency.equals(other.getBookingCancelCostCurrency())));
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
        if (getBookingCodeState() != null) {
            _hashCode += getBookingCodeState().hashCode();
        }
        if (getBookingCancelCost() != null) {
            _hashCode += getBookingCancelCost().hashCode();
        }
        if (getBookingCancelCostCurrency() != null) {
            _hashCode += getBookingCancelCostCurrency().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CancelInformation.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelInformation"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCodeState");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCodeState"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCancelCost");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCancelCost"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCancelCostCurrency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCancelCostCurrency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
