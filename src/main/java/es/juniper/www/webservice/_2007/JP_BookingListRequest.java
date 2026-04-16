/**
 * JP_BookingListRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_BookingListRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BookingListRequestStartingBookingDate startingBookingDate;

    private es.juniper.www.webservice._2007.JP_BookingListRequestCancellationBookingDate cancellationBookingDate;

    private es.juniper.www.webservice._2007.JP_BookingListRequestModificationBookingDate modificationBookingDate;

    private es.juniper.www.webservice._2007.JP_BookingListRequestBookingDate bookingDate;

    private java.lang.String externalBookingReference;

    public JP_BookingListRequest() {
    }

    public JP_BookingListRequest(
           es.juniper.www.webservice._2007.JP_BookingListRequestStartingBookingDate startingBookingDate,
           es.juniper.www.webservice._2007.JP_BookingListRequestCancellationBookingDate cancellationBookingDate,
           es.juniper.www.webservice._2007.JP_BookingListRequestModificationBookingDate modificationBookingDate,
           es.juniper.www.webservice._2007.JP_BookingListRequestBookingDate bookingDate,
           java.lang.String externalBookingReference) {
           this.startingBookingDate = startingBookingDate;
           this.cancellationBookingDate = cancellationBookingDate;
           this.modificationBookingDate = modificationBookingDate;
           this.bookingDate = bookingDate;
           this.externalBookingReference = externalBookingReference;
    }


    /**
     * Gets the startingBookingDate value for this JP_BookingListRequest.
     * 
     * @return startingBookingDate
     */
    public es.juniper.www.webservice._2007.JP_BookingListRequestStartingBookingDate getStartingBookingDate() {
        return startingBookingDate;
    }


    /**
     * Sets the startingBookingDate value for this JP_BookingListRequest.
     * 
     * @param startingBookingDate
     */
    public void setStartingBookingDate(es.juniper.www.webservice._2007.JP_BookingListRequestStartingBookingDate startingBookingDate) {
        this.startingBookingDate = startingBookingDate;
    }


    /**
     * Gets the cancellationBookingDate value for this JP_BookingListRequest.
     * 
     * @return cancellationBookingDate
     */
    public es.juniper.www.webservice._2007.JP_BookingListRequestCancellationBookingDate getCancellationBookingDate() {
        return cancellationBookingDate;
    }


    /**
     * Sets the cancellationBookingDate value for this JP_BookingListRequest.
     * 
     * @param cancellationBookingDate
     */
    public void setCancellationBookingDate(es.juniper.www.webservice._2007.JP_BookingListRequestCancellationBookingDate cancellationBookingDate) {
        this.cancellationBookingDate = cancellationBookingDate;
    }


    /**
     * Gets the modificationBookingDate value for this JP_BookingListRequest.
     * 
     * @return modificationBookingDate
     */
    public es.juniper.www.webservice._2007.JP_BookingListRequestModificationBookingDate getModificationBookingDate() {
        return modificationBookingDate;
    }


    /**
     * Sets the modificationBookingDate value for this JP_BookingListRequest.
     * 
     * @param modificationBookingDate
     */
    public void setModificationBookingDate(es.juniper.www.webservice._2007.JP_BookingListRequestModificationBookingDate modificationBookingDate) {
        this.modificationBookingDate = modificationBookingDate;
    }


    /**
     * Gets the bookingDate value for this JP_BookingListRequest.
     * 
     * @return bookingDate
     */
    public es.juniper.www.webservice._2007.JP_BookingListRequestBookingDate getBookingDate() {
        return bookingDate;
    }


    /**
     * Sets the bookingDate value for this JP_BookingListRequest.
     * 
     * @param bookingDate
     */
    public void setBookingDate(es.juniper.www.webservice._2007.JP_BookingListRequestBookingDate bookingDate) {
        this.bookingDate = bookingDate;
    }


    /**
     * Gets the externalBookingReference value for this JP_BookingListRequest.
     * 
     * @return externalBookingReference
     */
    public java.lang.String getExternalBookingReference() {
        return externalBookingReference;
    }


    /**
     * Sets the externalBookingReference value for this JP_BookingListRequest.
     * 
     * @param externalBookingReference
     */
    public void setExternalBookingReference(java.lang.String externalBookingReference) {
        this.externalBookingReference = externalBookingReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BookingListRequest)) return false;
        JP_BookingListRequest other = (JP_BookingListRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.startingBookingDate==null && other.getStartingBookingDate()==null) || 
             (this.startingBookingDate!=null &&
              this.startingBookingDate.equals(other.getStartingBookingDate()))) &&
            ((this.cancellationBookingDate==null && other.getCancellationBookingDate()==null) || 
             (this.cancellationBookingDate!=null &&
              this.cancellationBookingDate.equals(other.getCancellationBookingDate()))) &&
            ((this.modificationBookingDate==null && other.getModificationBookingDate()==null) || 
             (this.modificationBookingDate!=null &&
              this.modificationBookingDate.equals(other.getModificationBookingDate()))) &&
            ((this.bookingDate==null && other.getBookingDate()==null) || 
             (this.bookingDate!=null &&
              this.bookingDate.equals(other.getBookingDate()))) &&
            ((this.externalBookingReference==null && other.getExternalBookingReference()==null) || 
             (this.externalBookingReference!=null &&
              this.externalBookingReference.equals(other.getExternalBookingReference())));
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
        if (getStartingBookingDate() != null) {
            _hashCode += getStartingBookingDate().hashCode();
        }
        if (getCancellationBookingDate() != null) {
            _hashCode += getCancellationBookingDate().hashCode();
        }
        if (getModificationBookingDate() != null) {
            _hashCode += getModificationBookingDate().hashCode();
        }
        if (getBookingDate() != null) {
            _hashCode += getBookingDate().hashCode();
        }
        if (getExternalBookingReference() != null) {
            _hashCode += getExternalBookingReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BookingListRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("startingBookingDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StartingBookingDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>StartingBookingDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationBookingDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationBookingDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>CancellationBookingDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("modificationBookingDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ModificationBookingDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>ModificationBookingDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>BookingDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalBookingReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalBookingReference"));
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
