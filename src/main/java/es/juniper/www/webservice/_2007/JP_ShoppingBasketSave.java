/**
 * JP_ShoppingBasketSave.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ShoppingBasketSave  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Login login;

    private es.juniper.www.webservice._2007.JP_ShoppingBasket shoppingBasket;

    private es.juniper.www.webservice._2007.JP_ShoppingBasketItems shoppingBasketItems;

    private es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions;

    private java.lang.String language;  // attribute

    private java.lang.String version;  // attribute

    public JP_ShoppingBasketSave() {
    }

    public JP_ShoppingBasketSave(
           es.juniper.www.webservice._2007.JP_Login login,
           es.juniper.www.webservice._2007.JP_ShoppingBasket shoppingBasket,
           es.juniper.www.webservice._2007.JP_ShoppingBasketItems shoppingBasketItems,
           es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions,
           java.lang.String language,
           java.lang.String version) {
           this.login = login;
           this.shoppingBasket = shoppingBasket;
           this.shoppingBasketItems = shoppingBasketItems;
           this.restrictedOptions = restrictedOptions;
           this.language = language;
           this.version = version;
    }


    /**
     * Gets the login value for this JP_ShoppingBasketSave.
     * 
     * @return login
     */
    public es.juniper.www.webservice._2007.JP_Login getLogin() {
        return login;
    }


    /**
     * Sets the login value for this JP_ShoppingBasketSave.
     * 
     * @param login
     */
    public void setLogin(es.juniper.www.webservice._2007.JP_Login login) {
        this.login = login;
    }


    /**
     * Gets the shoppingBasket value for this JP_ShoppingBasketSave.
     * 
     * @return shoppingBasket
     */
    public es.juniper.www.webservice._2007.JP_ShoppingBasket getShoppingBasket() {
        return shoppingBasket;
    }


    /**
     * Sets the shoppingBasket value for this JP_ShoppingBasketSave.
     * 
     * @param shoppingBasket
     */
    public void setShoppingBasket(es.juniper.www.webservice._2007.JP_ShoppingBasket shoppingBasket) {
        this.shoppingBasket = shoppingBasket;
    }


    /**
     * Gets the shoppingBasketItems value for this JP_ShoppingBasketSave.
     * 
     * @return shoppingBasketItems
     */
    public es.juniper.www.webservice._2007.JP_ShoppingBasketItems getShoppingBasketItems() {
        return shoppingBasketItems;
    }


    /**
     * Sets the shoppingBasketItems value for this JP_ShoppingBasketSave.
     * 
     * @param shoppingBasketItems
     */
    public void setShoppingBasketItems(es.juniper.www.webservice._2007.JP_ShoppingBasketItems shoppingBasketItems) {
        this.shoppingBasketItems = shoppingBasketItems;
    }


    /**
     * Gets the restrictedOptions value for this JP_ShoppingBasketSave.
     * 
     * @return restrictedOptions
     */
    public es.juniper.www.webservice._2007.JP_RestrictedOption[] getRestrictedOptions() {
        return restrictedOptions;
    }


    /**
     * Sets the restrictedOptions value for this JP_ShoppingBasketSave.
     * 
     * @param restrictedOptions
     */
    public void setRestrictedOptions(es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions) {
        this.restrictedOptions = restrictedOptions;
    }


    /**
     * Gets the language value for this JP_ShoppingBasketSave.
     * 
     * @return language
     */
    public java.lang.String getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_ShoppingBasketSave.
     * 
     * @param language
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }


    /**
     * Gets the version value for this JP_ShoppingBasketSave.
     * 
     * @return version
     */
    public java.lang.String getVersion() {
        return version;
    }


    /**
     * Sets the version value for this JP_ShoppingBasketSave.
     * 
     * @param version
     */
    public void setVersion(java.lang.String version) {
        this.version = version;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ShoppingBasketSave)) return false;
        JP_ShoppingBasketSave other = (JP_ShoppingBasketSave) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.login==null && other.getLogin()==null) || 
             (this.login!=null &&
              this.login.equals(other.getLogin()))) &&
            ((this.shoppingBasket==null && other.getShoppingBasket()==null) || 
             (this.shoppingBasket!=null &&
              this.shoppingBasket.equals(other.getShoppingBasket()))) &&
            ((this.shoppingBasketItems==null && other.getShoppingBasketItems()==null) || 
             (this.shoppingBasketItems!=null &&
              this.shoppingBasketItems.equals(other.getShoppingBasketItems()))) &&
            ((this.restrictedOptions==null && other.getRestrictedOptions()==null) || 
             (this.restrictedOptions!=null &&
              java.util.Arrays.equals(this.restrictedOptions, other.getRestrictedOptions()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
            ((this.version==null && other.getVersion()==null) || 
             (this.version!=null &&
              this.version.equals(other.getVersion())));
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
        if (getLogin() != null) {
            _hashCode += getLogin().hashCode();
        }
        if (getShoppingBasket() != null) {
            _hashCode += getShoppingBasket().hashCode();
        }
        if (getShoppingBasketItems() != null) {
            _hashCode += getShoppingBasketItems().hashCode();
        }
        if (getRestrictedOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRestrictedOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRestrictedOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        if (getVersion() != null) {
            _hashCode += getVersion().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ShoppingBasketSave.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketSave"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("language");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Language"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("version");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Version"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("login");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Login"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Login"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("restrictedOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RestrictedOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedOption"));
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
