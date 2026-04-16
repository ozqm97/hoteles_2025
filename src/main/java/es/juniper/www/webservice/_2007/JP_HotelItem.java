/**
 * JP_HotelItem.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelItem  extends es.juniper.www.webservice._2007.JP_BaseItem  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ItemHotelInfo hotelInfo;

    private es.juniper.www.webservice._2007.JP_Board board;

    private es.juniper.www.webservice._2007.JP_ItemHotelRoom[] hotelRooms;

    private es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private boolean paymentDestination;  // attribute

    public JP_HotelItem() {
    }

    public JP_HotelItem(
           java.lang.String itemId,
           es.juniper.www.webservice._2007.JP_ItemStatus status,
           es.juniper.www.webservice._2007.JP_ExternalInfo externalInfo,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_ModificationInfo modifications,
           java.util.Date start,
           java.util.Date end,
           boolean paymentDestination,
           es.juniper.www.webservice._2007.JP_ItemHotelInfo hotelInfo,
           es.juniper.www.webservice._2007.JP_Board board,
           es.juniper.www.webservice._2007.JP_ItemHotelRoom[] hotelRooms,
           es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_Supplier supplier) {
        super(
            itemId,
            status,
            externalInfo,
            prices,
            cancellationPolicy,
            cancellationPolicyCost,
            comments,
            modifications);
        this.start = start;
        this.end = end;
        this.paymentDestination = paymentDestination;
        this.hotelInfo = hotelInfo;
        this.board = board;
        this.hotelRooms = hotelRooms;
        this.additionalElements = additionalElements;
        this.supplier = supplier;
    }


    /**
     * Gets the hotelInfo value for this JP_HotelItem.
     * 
     * @return hotelInfo
     */
    public es.juniper.www.webservice._2007.JP_ItemHotelInfo getHotelInfo() {
        return hotelInfo;
    }


    /**
     * Sets the hotelInfo value for this JP_HotelItem.
     * 
     * @param hotelInfo
     */
    public void setHotelInfo(es.juniper.www.webservice._2007.JP_ItemHotelInfo hotelInfo) {
        this.hotelInfo = hotelInfo;
    }


    /**
     * Gets the board value for this JP_HotelItem.
     * 
     * @return board
     */
    public es.juniper.www.webservice._2007.JP_Board getBoard() {
        return board;
    }


    /**
     * Sets the board value for this JP_HotelItem.
     * 
     * @param board
     */
    public void setBoard(es.juniper.www.webservice._2007.JP_Board board) {
        this.board = board;
    }


    /**
     * Gets the hotelRooms value for this JP_HotelItem.
     * 
     * @return hotelRooms
     */
    public es.juniper.www.webservice._2007.JP_ItemHotelRoom[] getHotelRooms() {
        return hotelRooms;
    }


    /**
     * Sets the hotelRooms value for this JP_HotelItem.
     * 
     * @param hotelRooms
     */
    public void setHotelRooms(es.juniper.www.webservice._2007.JP_ItemHotelRoom[] hotelRooms) {
        this.hotelRooms = hotelRooms;
    }


    /**
     * Gets the additionalElements value for this JP_HotelItem.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_HotelAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_HotelItem.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_HotelAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the supplier value for this JP_HotelItem.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_HotelItem.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the start value for this JP_HotelItem.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_HotelItem.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_HotelItem.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_HotelItem.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the paymentDestination value for this JP_HotelItem.
     * 
     * @return paymentDestination
     */
    public boolean isPaymentDestination() {
        return paymentDestination;
    }


    /**
     * Sets the paymentDestination value for this JP_HotelItem.
     * 
     * @param paymentDestination
     */
    public void setPaymentDestination(boolean paymentDestination) {
        this.paymentDestination = paymentDestination;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelItem)) return false;
        JP_HotelItem other = (JP_HotelItem) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.hotelInfo==null && other.getHotelInfo()==null) || 
             (this.hotelInfo!=null &&
              this.hotelInfo.equals(other.getHotelInfo()))) &&
            ((this.board==null && other.getBoard()==null) || 
             (this.board!=null &&
              this.board.equals(other.getBoard()))) &&
            ((this.hotelRooms==null && other.getHotelRooms()==null) || 
             (this.hotelRooms!=null &&
              java.util.Arrays.equals(this.hotelRooms, other.getHotelRooms()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.paymentDestination == other.isPaymentDestination();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getHotelInfo() != null) {
            _hashCode += getHotelInfo().hashCode();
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
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += (isPaymentDestination() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelItem.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelItem"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentDestination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentDestination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemHotelInfo"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemHotelRoom"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRoom"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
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
