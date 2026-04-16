/**
 * JP_BaseElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JP_BaseElement  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private java.lang.String externalItemReference;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    private es.juniper.www.webservice._2007.JP_Comment[] comments;

    private es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard;

    private java.lang.String elementId;  // attribute

    public JP_BaseElement() {
    }

    public JP_BaseElement(
    		java.lang.String elementId,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           java.lang.String externalItemReference,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard
           ) {
           this.bookingCode = bookingCode;
           this.externalItemReference = externalItemReference;
           this.relPaxesDist = relPaxesDist;
           this.comments = comments;
           this.creditCard = creditCard;
           this.elementId = elementId;
    }


    /**
     * Gets the bookingCode value for this JP_BaseElement.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_BaseElement.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the externalItemReference value for this JP_BaseElement.
     * 
     * @return externalItemReference
     */
    public java.lang.String getExternalItemReference() {
        return externalItemReference;
    }


    /**
     * Sets the externalItemReference value for this JP_BaseElement.
     * 
     * @param externalItemReference
     */
    public void setExternalItemReference(java.lang.String externalItemReference) {
        this.externalItemReference = externalItemReference;
    }


    /**
     * Gets the relPaxesDist value for this JP_BaseElement.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_BaseElement.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the comments value for this JP_BaseElement.
     * 
     * @return comments
     */
    public es.juniper.www.webservice._2007.JP_Comment[] getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this JP_BaseElement.
     * 
     * @param comments
     */
    public void setComments(es.juniper.www.webservice._2007.JP_Comment[] comments) {
        this.comments = comments;
    }


    /**
     * Gets the creditCard value for this JP_BaseElement.
     * 
     * @return creditCard
     */
    public es.juniper.www.webservice._2007.JP_CreditCardInfo getCreditCard() {
        return creditCard;
    }


    /**
     * Sets the creditCard value for this JP_BaseElement.
     * 
     * @param creditCard
     */
    public void setCreditCard(es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard) {
        this.creditCard = creditCard;
    }


    /**
     * Gets the elementId value for this JP_BaseElement.
     * 
     * @return elementId
     */
    public java.lang.String getElementId() {
        return elementId;
    }


    /**
     * Sets the elementId value for this JP_BaseElement.
     * 
     * @param elementId
     */
    public void setElementId(java.lang.String elementId) {
        this.elementId = elementId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BaseElement)) return false;
        JP_BaseElement other = (JP_BaseElement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bookingCode==null && other.getBookingCode()==null) || 
             (this.bookingCode!=null &&
              this.bookingCode.equals(other.getBookingCode()))) &&
            ((this.externalItemReference==null && other.getExternalItemReference()==null) || 
             (this.externalItemReference!=null &&
              this.externalItemReference.equals(other.getExternalItemReference()))) &&
            ((this.relPaxesDist==null && other.getRelPaxesDist()==null) || 
             (this.relPaxesDist!=null &&
              java.util.Arrays.equals(this.relPaxesDist, other.getRelPaxesDist()))) &&
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              java.util.Arrays.equals(this.comments, other.getComments()))) &&
            ((this.creditCard==null && other.getCreditCard()==null) || 
             (this.creditCard!=null &&
              this.creditCard.equals(other.getCreditCard()))) &&
            ((this.elementId==null && other.getElementId()==null) || 
             (this.elementId!=null &&
              this.elementId.equals(other.getElementId())));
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
        if (getBookingCode() != null) {
            _hashCode += getBookingCode().hashCode();
        }
        if (getExternalItemReference() != null) {
            _hashCode += getExternalItemReference().hashCode();
        }
        if (getRelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxesDist(), i);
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
        if (getCreditCard() != null) {
            _hashCode += getCreditCard().hashCode();
        }
        if (getElementId() != null) {
            _hashCode += getElementId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BaseElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaseElement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("elementId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ElementId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalItemReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalItemReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist"));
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
        elemField.setFieldName("creditCard");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCard"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardInfo"));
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
