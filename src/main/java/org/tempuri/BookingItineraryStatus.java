/**
 * BookingItineraryStatus.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BookingItineraryStatus  implements java.io.Serializable {
    private AvailabilityStatus availability;  // attribute

    private org.tempuri.BookAffiliateStatus book;  // attribute

    private org.tempuri.EffectiveStatus effective;  // attribute

    private org.tempuri.PaymentStatus payment;  // attribute

    private org.tempuri.ProcessStatus process;  // attribute

    public BookingItineraryStatus() {
    }

    public BookingItineraryStatus(
           AvailabilityStatus availability,
           org.tempuri.BookAffiliateStatus book,
           org.tempuri.EffectiveStatus effective,
           org.tempuri.PaymentStatus payment,
           org.tempuri.ProcessStatus process) {
           this.availability = availability;
           this.book = book;
           this.effective = effective;
           this.payment = payment;
           this.process = process;
    }


    /**
     * Gets the availability value for this BookingItineraryStatus.
     * 
     * @return availability
     */
    public AvailabilityStatus getAvailability() {
        return availability;
    }


    /**
     * Sets the availability value for this BookingItineraryStatus.
     * 
     * @param availability
     */
    public void setAvailability(AvailabilityStatus availability) {
        this.availability = availability;
    }


    /**
     * Gets the book value for this BookingItineraryStatus.
     * 
     * @return book
     */
    public org.tempuri.BookAffiliateStatus getBook() {
        return book;
    }


    /**
     * Sets the book value for this BookingItineraryStatus.
     * 
     * @param book
     */
    public void setBook(org.tempuri.BookAffiliateStatus book) {
        this.book = book;
    }


    /**
     * Gets the effective value for this BookingItineraryStatus.
     * 
     * @return effective
     */
    public org.tempuri.EffectiveStatus getEffective() {
        return effective;
    }


    /**
     * Sets the effective value for this BookingItineraryStatus.
     * 
     * @param effective
     */
    public void setEffective(org.tempuri.EffectiveStatus effective) {
        this.effective = effective;
    }


    /**
     * Gets the payment value for this BookingItineraryStatus.
     * 
     * @return payment
     */
    public org.tempuri.PaymentStatus getPayment() {
        return payment;
    }


    /**
     * Sets the payment value for this BookingItineraryStatus.
     * 
     * @param payment
     */
    public void setPayment(org.tempuri.PaymentStatus payment) {
        this.payment = payment;
    }


    /**
     * Gets the process value for this BookingItineraryStatus.
     * 
     * @return process
     */
    public org.tempuri.ProcessStatus getProcess() {
        return process;
    }


    /**
     * Sets the process value for this BookingItineraryStatus.
     * 
     * @param process
     */
    public void setProcess(org.tempuri.ProcessStatus process) {
        this.process = process;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BookingItineraryStatus)) return false;
        BookingItineraryStatus other = (BookingItineraryStatus) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.availability==null && other.getAvailability()==null) || 
             (this.availability!=null &&
              this.availability.equals(other.getAvailability()))) &&
            ((this.book==null && other.getBook()==null) || 
             (this.book!=null &&
              this.book.equals(other.getBook()))) &&
            ((this.effective==null && other.getEffective()==null) || 
             (this.effective!=null &&
              this.effective.equals(other.getEffective()))) &&
            ((this.payment==null && other.getPayment()==null) || 
             (this.payment!=null &&
              this.payment.equals(other.getPayment()))) &&
            ((this.process==null && other.getProcess()==null) || 
             (this.process!=null &&
              this.process.equals(other.getProcess())));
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
        if (getAvailability() != null) {
            _hashCode += getAvailability().hashCode();
        }
        if (getBook() != null) {
            _hashCode += getBook().hashCode();
        }
        if (getEffective() != null) {
            _hashCode += getEffective().hashCode();
        }
        if (getPayment() != null) {
            _hashCode += getPayment().hashCode();
        }
        if (getProcess() != null) {
            _hashCode += getProcess().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BookingItineraryStatus.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookingItineraryStatus"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("availability");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Availability"));
        attrField.setXmlType(new javax.xml.namespace.QName("", "AvailabilityStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("book");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Book"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookAffiliateStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("effective");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Effective"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "EffectiveStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("payment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Payment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("process");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Process"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ProcessStatus"));
        typeDesc.addFieldDesc(attrField);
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
