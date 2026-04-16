/**
 * JP_CreditCardFee.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CreditCardFee  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Price price;

    private es.juniper.www.webservice._2007.JP_CreditCardType cardCode;  // attribute

    private java.lang.String name;  // attribute

    private boolean perPax;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_CreditCardFee() {
    }

    public JP_CreditCardFee(
           es.juniper.www.webservice._2007.JP_Price price,
           es.juniper.www.webservice._2007.JP_CreditCardType cardCode,
           java.lang.String name,
           boolean perPax,
           java.lang.String ratePlanCode) {
           this.price = price;
           this.cardCode = cardCode;
           this.name = name;
           this.perPax = perPax;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the price value for this JP_CreditCardFee.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_Price getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_CreditCardFee.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_Price price) {
        this.price = price;
    }


    /**
     * Gets the cardCode value for this JP_CreditCardFee.
     * 
     * @return cardCode
     */
    public es.juniper.www.webservice._2007.JP_CreditCardType getCardCode() {
        return cardCode;
    }


    /**
     * Sets the cardCode value for this JP_CreditCardFee.
     * 
     * @param cardCode
     */
    public void setCardCode(es.juniper.www.webservice._2007.JP_CreditCardType cardCode) {
        this.cardCode = cardCode;
    }


    /**
     * Gets the name value for this JP_CreditCardFee.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CreditCardFee.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the perPax value for this JP_CreditCardFee.
     * 
     * @return perPax
     */
    public boolean isPerPax() {
        return perPax;
    }


    /**
     * Sets the perPax value for this JP_CreditCardFee.
     * 
     * @param perPax
     */
    public void setPerPax(boolean perPax) {
        this.perPax = perPax;
    }


    /**
     * Gets the ratePlanCode value for this JP_CreditCardFee.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_CreditCardFee.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CreditCardFee)) return false;
        JP_CreditCardFee other = (JP_CreditCardFee) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            ((this.cardCode==null && other.getCardCode()==null) || 
             (this.cardCode!=null &&
              this.cardCode.equals(other.getCardCode()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            this.perPax == other.isPerPax() &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode())));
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
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        if (getCardCode() != null) {
            _hashCode += getCardCode().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        _hashCode += (isPerPax() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CreditCardFee.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardFee"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cardCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CardCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("name");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Name"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("perPax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PerPax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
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
