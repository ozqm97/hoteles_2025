/**
 * BookResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BookResponse  implements java.io.Serializable {
    private org.tempuri.BookingResponse bookResult;

    public BookResponse() {
    }

    public BookResponse(
           org.tempuri.BookingResponse bookResult) {
           this.bookResult = bookResult;
    }


    /**
     * Gets the bookResult value for this BookResponse.
     * 
     * @return bookResult
     */
    public org.tempuri.BookingResponse getBookResult() {
        return bookResult;
    }


    /**
     * Sets the bookResult value for this BookResponse.
     * 
     * @param bookResult
     */
    public void setBookResult(org.tempuri.BookingResponse bookResult) {
        this.bookResult = bookResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BookResponse)) return false;
        BookResponse other = (BookResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bookResult==null && other.getBookResult()==null) || 
             (this.bookResult!=null &&
              this.bookResult.equals(other.getBookResult())));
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
        if (getBookResult() != null) {
            _hashCode += getBookResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BookResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BookResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BookResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookingResponse"));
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
