/**
 * JP_HotelOptionCheckAvail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelOptionCheckAvail  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private es.juniper.www.webservice._2007.JP_Board board;

    private es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms;

    private es.juniper.www.webservice._2007.JP_Comment[] comments;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_HotelContent hotelContent;

    private java.lang.String ratePlanCode;  // attribute

    private boolean paymentDestination;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    public JP_HotelOptionCheckAvail() {
    }

    public JP_HotelOptionCheckAvail(
           es.juniper.www.webservice._2007.JP_Supplier supplier,
           es.juniper.www.webservice._2007.JP_Board board,
           es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_HotelContent hotelContent,
           java.lang.String ratePlanCode,
           boolean paymentDestination,
           es.juniper.www.webservice._2007.JP_AvailStatus status) {
           this.supplier = supplier;
           this.board = board;
           this.hotelRooms = hotelRooms;
           this.comments = comments;
           this.prices = prices;
           this.additionalElements = additionalElements;
           this.hotelContent = hotelContent;
           this.ratePlanCode = ratePlanCode;
           this.paymentDestination = paymentDestination;
           this.status = status;
    }


    /**
     * Gets the supplier value for this JP_HotelOptionCheckAvail.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_HotelOptionCheckAvail.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the board value for this JP_HotelOptionCheckAvail.
     * 
     * @return board
     */
    public es.juniper.www.webservice._2007.JP_Board getBoard() {
        return board;
    }


    /**
     * Sets the board value for this JP_HotelOptionCheckAvail.
     * 
     * @param board
     */
    public void setBoard(es.juniper.www.webservice._2007.JP_Board board) {
        this.board = board;
    }


    /**
     * Gets the hotelRooms value for this JP_HotelOptionCheckAvail.
     * 
     * @return hotelRooms
     */
    public es.juniper.www.webservice._2007.JP_HotelRoom[] getHotelRooms() {
        return hotelRooms;
    }


    /**
     * Sets the hotelRooms value for this JP_HotelOptionCheckAvail.
     * 
     * @param hotelRooms
     */
    public void setHotelRooms(es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms) {
        this.hotelRooms = hotelRooms;
    }


    /**
     * Gets the comments value for this JP_HotelOptionCheckAvail.
     * 
     * @return comments
     */
    public es.juniper.www.webservice._2007.JP_Comment[] getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this JP_HotelOptionCheckAvail.
     * 
     * @param comments
     */
    public void setComments(es.juniper.www.webservice._2007.JP_Comment[] comments) {
        this.comments = comments;
    }


    /**
     * Gets the prices value for this JP_HotelOptionCheckAvail.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_HotelOptionCheckAvail.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the additionalElements value for this JP_HotelOptionCheckAvail.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_HotelAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_HotelOptionCheckAvail.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the hotelContent value for this JP_HotelOptionCheckAvail.
     * 
     * @return hotelContent
     */
    public es.juniper.www.webservice._2007.JP_HotelContent getHotelContent() {
        return hotelContent;
    }


    /**
     * Sets the hotelContent value for this JP_HotelOptionCheckAvail.
     * 
     * @param hotelContent
     */
    public void setHotelContent(es.juniper.www.webservice._2007.JP_HotelContent hotelContent) {
        this.hotelContent = hotelContent;
    }


    /**
     * Gets the ratePlanCode value for this JP_HotelOptionCheckAvail.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_HotelOptionCheckAvail.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the paymentDestination value for this JP_HotelOptionCheckAvail.
     * 
     * @return paymentDestination
     */
    public boolean isPaymentDestination() {
        return paymentDestination;
    }


    /**
     * Sets the paymentDestination value for this JP_HotelOptionCheckAvail.
     * 
     * @param paymentDestination
     */
    public void setPaymentDestination(boolean paymentDestination) {
        this.paymentDestination = paymentDestination;
    }


    /**
     * Gets the status value for this JP_HotelOptionCheckAvail.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_HotelOptionCheckAvail.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelOptionCheckAvail)) return false;
        JP_HotelOptionCheckAvail other = (JP_HotelOptionCheckAvail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            ((this.board==null && other.getBoard()==null) || 
             (this.board!=null &&
              this.board.equals(other.getBoard()))) &&
            ((this.hotelRooms==null && other.getHotelRooms()==null) || 
             (this.hotelRooms!=null &&
              java.util.Arrays.equals(this.hotelRooms, other.getHotelRooms()))) &&
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              java.util.Arrays.equals(this.comments, other.getComments()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.hotelContent==null && other.getHotelContent()==null) || 
             (this.hotelContent!=null &&
              this.hotelContent.equals(other.getHotelContent()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            this.paymentDestination == other.isPaymentDestination() &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus())));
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
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        if (getBoard() != null) {
            _hashCode += getBoard().hashCode();
        }
        if (getHotelRooms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelRooms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelRooms(), i);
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
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getHotelContent() != null) {
            _hashCode += getHotelContent().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        _hashCode += (isPaymentDestination() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelOptionCheckAvail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionCheckAvail"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentDestination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentDestination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("board");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Board"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelRooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoom"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRoom"));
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
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContent"));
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
