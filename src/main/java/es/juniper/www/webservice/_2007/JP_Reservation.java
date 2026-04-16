/**
 * JP_Reservation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Reservation  implements java.io.Serializable {
    private java.lang.String externalBookingReference;

    private es.juniper.www.webservice._2007.JP_Holder holder;

    private es.juniper.www.webservice._2007.JP_Pax[] paxes;

    private es.juniper.www.webservice._2007.JP_Comment[] comments;

    private java.lang.Integer finalCustomerCode;

    private es.juniper.www.webservice._2007.JP_AgencyData[] agenciesData;

    private es.juniper.www.webservice._2007.JP_Items items;

    private int reservationCode;  // attribute

    private java.lang.String locator;  // attribute

    private java.lang.String bookingChannel;  // attribute

    private es.juniper.www.webservice._2007.JP_ResStatus status;  // attribute

    private java.lang.String language;  // attribute

    public JP_Reservation() {
    }

    public JP_Reservation(
           java.lang.String externalBookingReference,
           es.juniper.www.webservice._2007.JP_Holder holder,
           es.juniper.www.webservice._2007.JP_Pax[] paxes,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           java.lang.Integer finalCustomerCode,
           es.juniper.www.webservice._2007.JP_AgencyData[] agenciesData,
           es.juniper.www.webservice._2007.JP_Items items,
           int reservationCode,
           java.lang.String locator,
           java.lang.String bookingChannel,
           es.juniper.www.webservice._2007.JP_ResStatus status,
           java.lang.String language) {
           this.externalBookingReference = externalBookingReference;
           this.holder = holder;
           this.paxes = paxes;
           this.comments = comments;
           this.finalCustomerCode = finalCustomerCode;
           this.agenciesData = agenciesData;
           this.items = items;
           this.reservationCode = reservationCode;
           this.locator = locator;
           this.bookingChannel = bookingChannel;
           this.status = status;
           this.language = language;
    }


    /**
     * Gets the externalBookingReference value for this JP_Reservation.
     * 
     * @return externalBookingReference
     */
    public java.lang.String getExternalBookingReference() {
        return externalBookingReference;
    }


    /**
     * Sets the externalBookingReference value for this JP_Reservation.
     * 
     * @param externalBookingReference
     */
    public void setExternalBookingReference(java.lang.String externalBookingReference) {
        this.externalBookingReference = externalBookingReference;
    }


    /**
     * Gets the holder value for this JP_Reservation.
     * 
     * @return holder
     */
    public es.juniper.www.webservice._2007.JP_Holder getHolder() {
        return holder;
    }


    /**
     * Sets the holder value for this JP_Reservation.
     * 
     * @param holder
     */
    public void setHolder(es.juniper.www.webservice._2007.JP_Holder holder) {
        this.holder = holder;
    }


    /**
     * Gets the paxes value for this JP_Reservation.
     * 
     * @return paxes
     */
    public es.juniper.www.webservice._2007.JP_Pax[] getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this JP_Reservation.
     * 
     * @param paxes
     */
    public void setPaxes(es.juniper.www.webservice._2007.JP_Pax[] paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the comments value for this JP_Reservation.
     * 
     * @return comments
     */
    public es.juniper.www.webservice._2007.JP_Comment[] getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this JP_Reservation.
     * 
     * @param comments
     */
    public void setComments(es.juniper.www.webservice._2007.JP_Comment[] comments) {
        this.comments = comments;
    }


    /**
     * Gets the finalCustomerCode value for this JP_Reservation.
     * 
     * @return finalCustomerCode
     */
    public java.lang.Integer getFinalCustomerCode() {
        return finalCustomerCode;
    }


    /**
     * Sets the finalCustomerCode value for this JP_Reservation.
     * 
     * @param finalCustomerCode
     */
    public void setFinalCustomerCode(java.lang.Integer finalCustomerCode) {
        this.finalCustomerCode = finalCustomerCode;
    }


    /**
     * Gets the agenciesData value for this JP_Reservation.
     * 
     * @return agenciesData
     */
    public es.juniper.www.webservice._2007.JP_AgencyData[] getAgenciesData() {
        return agenciesData;
    }


    /**
     * Sets the agenciesData value for this JP_Reservation.
     * 
     * @param agenciesData
     */
    public void setAgenciesData(es.juniper.www.webservice._2007.JP_AgencyData[] agenciesData) {
        this.agenciesData = agenciesData;
    }


    /**
     * Gets the items value for this JP_Reservation.
     * 
     * @return items
     */
    public es.juniper.www.webservice._2007.JP_Items getItems() {
        return items;
    }


    /**
     * Sets the items value for this JP_Reservation.
     * 
     * @param items
     */
    public void setItems(es.juniper.www.webservice._2007.JP_Items items) {
        this.items = items;
    }


    /**
     * Gets the reservationCode value for this JP_Reservation.
     * 
     * @return reservationCode
     */
    public int getReservationCode() {
        return reservationCode;
    }


    /**
     * Sets the reservationCode value for this JP_Reservation.
     * 
     * @param reservationCode
     */
    public void setReservationCode(int reservationCode) {
        this.reservationCode = reservationCode;
    }


    /**
     * Gets the locator value for this JP_Reservation.
     * 
     * @return locator
     */
    public java.lang.String getLocator() {
        return locator;
    }


    /**
     * Sets the locator value for this JP_Reservation.
     * 
     * @param locator
     */
    public void setLocator(java.lang.String locator) {
        this.locator = locator;
    }


    /**
     * Gets the bookingChannel value for this JP_Reservation.
     * 
     * @return bookingChannel
     */
    public java.lang.String getBookingChannel() {
        return bookingChannel;
    }


    /**
     * Sets the bookingChannel value for this JP_Reservation.
     * 
     * @param bookingChannel
     */
    public void setBookingChannel(java.lang.String bookingChannel) {
        this.bookingChannel = bookingChannel;
    }


    /**
     * Gets the status value for this JP_Reservation.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_ResStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_Reservation.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_ResStatus status) {
        this.status = status;
    }


    /**
     * Gets the language value for this JP_Reservation.
     * 
     * @return language
     */
    public java.lang.String getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_Reservation.
     * 
     * @param language
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Reservation)) return false;
        JP_Reservation other = (JP_Reservation) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.externalBookingReference==null && other.getExternalBookingReference()==null) || 
             (this.externalBookingReference!=null &&
              this.externalBookingReference.equals(other.getExternalBookingReference()))) &&
            ((this.holder==null && other.getHolder()==null) || 
             (this.holder!=null &&
              this.holder.equals(other.getHolder()))) &&
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              java.util.Arrays.equals(this.paxes, other.getPaxes()))) &&
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              java.util.Arrays.equals(this.comments, other.getComments()))) &&
            ((this.finalCustomerCode==null && other.getFinalCustomerCode()==null) || 
             (this.finalCustomerCode!=null &&
              this.finalCustomerCode.equals(other.getFinalCustomerCode()))) &&
            ((this.agenciesData==null && other.getAgenciesData()==null) || 
             (this.agenciesData!=null &&
              java.util.Arrays.equals(this.agenciesData, other.getAgenciesData()))) &&
            ((this.items==null && other.getItems()==null) || 
             (this.items!=null &&
              this.items.equals(other.getItems()))) &&
            this.reservationCode == other.getReservationCode() &&
            ((this.locator==null && other.getLocator()==null) || 
             (this.locator!=null &&
              this.locator.equals(other.getLocator()))) &&
            ((this.bookingChannel==null && other.getBookingChannel()==null) || 
             (this.bookingChannel!=null &&
              this.bookingChannel.equals(other.getBookingChannel()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage())));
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
        if (getExternalBookingReference() != null) {
            _hashCode += getExternalBookingReference().hashCode();
        }
        if (getHolder() != null) {
            _hashCode += getHolder().hashCode();
        }
        if (getPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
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
        if (getFinalCustomerCode() != null) {
            _hashCode += getFinalCustomerCode().hashCode();
        }
        if (getAgenciesData() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAgenciesData());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAgenciesData(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getItems() != null) {
            _hashCode += getItems().hashCode();
        }
        _hashCode += getReservationCode();
        if (getLocator() != null) {
            _hashCode += getLocator().hashCode();
        }
        if (getBookingChannel() != null) {
            _hashCode += getBookingChannel().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Reservation.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Reservation"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("reservationCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ReservationCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("locator");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Locator"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bookingChannel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BookingChannel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("language");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Language"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalBookingReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalBookingReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("holder");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Holder"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Holder"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Paxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Pax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Pax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Comment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("finalCustomerCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agenciesData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgenciesData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyData"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("items");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Items"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Items"));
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
