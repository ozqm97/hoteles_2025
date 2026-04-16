/**
 * JP_ShoppingBasketResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ShoppingBasketResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ErrorType[] errors;

    private es.juniper.www.webservice._2007.JP_Warnings warnings;

    private es.juniper.www.webservice._2007.JP_ShoppingBasket shoppingBasket;

    private es.juniper.www.webservice._2007.JP_ShoppingBasketItems shoppingBasketItems;

    private java.lang.String url;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    private java.lang.String intCode;  // attribute

    public JP_ShoppingBasketResult() {
    }

    public JP_ShoppingBasketResult(
           es.juniper.www.webservice._2007.JP_ErrorType[] errors,
           es.juniper.www.webservice._2007.JP_Warnings warnings,
           es.juniper.www.webservice._2007.JP_ShoppingBasket shoppingBasket,
           es.juniper.www.webservice._2007.JP_ShoppingBasketItems shoppingBasketItems,
           java.lang.String url,
           java.util.Calendar timeStamp,
           java.lang.String intCode) {
           this.errors = errors;
           this.warnings = warnings;
           this.shoppingBasket = shoppingBasket;
           this.shoppingBasketItems = shoppingBasketItems;
           this.url = url;
           this.timeStamp = timeStamp;
           this.intCode = intCode;
    }


    /**
     * Gets the errors value for this JP_ShoppingBasketResult.
     * 
     * @return errors
     */
    public es.juniper.www.webservice._2007.JP_ErrorType[] getErrors() {
        return errors;
    }


    /**
     * Sets the errors value for this JP_ShoppingBasketResult.
     * 
     * @param errors
     */
    public void setErrors(es.juniper.www.webservice._2007.JP_ErrorType[] errors) {
        this.errors = errors;
    }


    /**
     * Gets the warnings value for this JP_ShoppingBasketResult.
     * 
     * @return warnings
     */
    public es.juniper.www.webservice._2007.JP_Warnings getWarnings() {
        return warnings;
    }


    /**
     * Sets the warnings value for this JP_ShoppingBasketResult.
     * 
     * @param warnings
     */
    public void setWarnings(es.juniper.www.webservice._2007.JP_Warnings warnings) {
        this.warnings = warnings;
    }


    /**
     * Gets the shoppingBasket value for this JP_ShoppingBasketResult.
     * 
     * @return shoppingBasket
     */
    public es.juniper.www.webservice._2007.JP_ShoppingBasket getShoppingBasket() {
        return shoppingBasket;
    }


    /**
     * Sets the shoppingBasket value for this JP_ShoppingBasketResult.
     * 
     * @param shoppingBasket
     */
    public void setShoppingBasket(es.juniper.www.webservice._2007.JP_ShoppingBasket shoppingBasket) {
        this.shoppingBasket = shoppingBasket;
    }


    /**
     * Gets the shoppingBasketItems value for this JP_ShoppingBasketResult.
     * 
     * @return shoppingBasketItems
     */
    public es.juniper.www.webservice._2007.JP_ShoppingBasketItems getShoppingBasketItems() {
        return shoppingBasketItems;
    }


    /**
     * Sets the shoppingBasketItems value for this JP_ShoppingBasketResult.
     * 
     * @param shoppingBasketItems
     */
    public void setShoppingBasketItems(es.juniper.www.webservice._2007.JP_ShoppingBasketItems shoppingBasketItems) {
        this.shoppingBasketItems = shoppingBasketItems;
    }


    /**
     * Gets the url value for this JP_ShoppingBasketResult.
     * 
     * @return url
     */
    public java.lang.String getUrl() {
        return url;
    }


    /**
     * Sets the url value for this JP_ShoppingBasketResult.
     * 
     * @param url
     */
    public void setUrl(java.lang.String url) {
        this.url = url;
    }


    /**
     * Gets the timeStamp value for this JP_ShoppingBasketResult.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_ShoppingBasketResult.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }


    /**
     * Gets the intCode value for this JP_ShoppingBasketResult.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_ShoppingBasketResult.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ShoppingBasketResult)) return false;
        JP_ShoppingBasketResult other = (JP_ShoppingBasketResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.errors==null && other.getErrors()==null) || 
             (this.errors!=null &&
              java.util.Arrays.equals(this.errors, other.getErrors()))) &&
            ((this.warnings==null && other.getWarnings()==null) || 
             (this.warnings!=null &&
              this.warnings.equals(other.getWarnings()))) &&
            ((this.shoppingBasket==null && other.getShoppingBasket()==null) || 
             (this.shoppingBasket!=null &&
              this.shoppingBasket.equals(other.getShoppingBasket()))) &&
            ((this.shoppingBasketItems==null && other.getShoppingBasketItems()==null) || 
             (this.shoppingBasketItems!=null &&
              this.shoppingBasketItems.equals(other.getShoppingBasketItems()))) &&
            ((this.url==null && other.getUrl()==null) || 
             (this.url!=null &&
              this.url.equals(other.getUrl()))) &&
            ((this.timeStamp==null && other.getTimeStamp()==null) || 
             (this.timeStamp!=null &&
              this.timeStamp.equals(other.getTimeStamp()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode())));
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
        if (getErrors() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getErrors());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getErrors(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getWarnings() != null) {
            _hashCode += getWarnings().hashCode();
        }
        if (getShoppingBasket() != null) {
            _hashCode += getShoppingBasket().hashCode();
        }
        if (getShoppingBasketItems() != null) {
            _hashCode += getShoppingBasketItems().hashCode();
        }
        if (getUrl() != null) {
            _hashCode += getUrl().hashCode();
        }
        if (getTimeStamp() != null) {
            _hashCode += getTimeStamp().hashCode();
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ShoppingBasketResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketResult"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("url");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Url"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeStamp");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeStamp"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errors");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Errors"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ErrorType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Error"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warnings");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Warnings"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Warnings"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shoppingBasket");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasket"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasket"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shoppingBasketItems");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketItems"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketItems"));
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
