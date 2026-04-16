/**
 * JP_Bag.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Bag  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ExtendedRelPaxBag[] relPaxes;

    private es.juniper.www.webservice._2007.JP_Price price;

    private java.lang.String[] descriptions;

    private es.juniper.www.webservice._2007.JP_BaggageType baggageType;  // attribute

    private int quantity;  // attribute

    private int weight;  // attribute

    private java.lang.String size;  // attribute

    public JP_Bag() {
    }

    public JP_Bag(
           es.juniper.www.webservice._2007.JP_ExtendedRelPaxBag[] relPaxes,
           es.juniper.www.webservice._2007.JP_Price price,
           java.lang.String[] descriptions,
           es.juniper.www.webservice._2007.JP_BaggageType baggageType,
           int quantity,
           int weight,
           java.lang.String size) {
           this.relPaxes = relPaxes;
           this.price = price;
           this.descriptions = descriptions;
           this.baggageType = baggageType;
           this.quantity = quantity;
           this.weight = weight;
           this.size = size;
    }


    /**
     * Gets the relPaxes value for this JP_Bag.
     * 
     * @return relPaxes
     */
    public es.juniper.www.webservice._2007.JP_ExtendedRelPaxBag[] getRelPaxes() {
        return relPaxes;
    }


    /**
     * Sets the relPaxes value for this JP_Bag.
     * 
     * @param relPaxes
     */
    public void setRelPaxes(es.juniper.www.webservice._2007.JP_ExtendedRelPaxBag[] relPaxes) {
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the price value for this JP_Bag.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_Price getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_Bag.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_Price price) {
        this.price = price;
    }


    /**
     * Gets the descriptions value for this JP_Bag.
     * 
     * @return descriptions
     */
    public java.lang.String[] getDescriptions() {
        return descriptions;
    }


    /**
     * Sets the descriptions value for this JP_Bag.
     * 
     * @param descriptions
     */
    public void setDescriptions(java.lang.String[] descriptions) {
        this.descriptions = descriptions;
    }


    /**
     * Gets the baggageType value for this JP_Bag.
     * 
     * @return baggageType
     */
    public es.juniper.www.webservice._2007.JP_BaggageType getBaggageType() {
        return baggageType;
    }


    /**
     * Sets the baggageType value for this JP_Bag.
     * 
     * @param baggageType
     */
    public void setBaggageType(es.juniper.www.webservice._2007.JP_BaggageType baggageType) {
        this.baggageType = baggageType;
    }


    /**
     * Gets the quantity value for this JP_Bag.
     * 
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }


    /**
     * Sets the quantity value for this JP_Bag.
     * 
     * @param quantity
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    /**
     * Gets the weight value for this JP_Bag.
     * 
     * @return weight
     */
    public int getWeight() {
        return weight;
    }


    /**
     * Sets the weight value for this JP_Bag.
     * 
     * @param weight
     */
    public void setWeight(int weight) {
        this.weight = weight;
    }


    /**
     * Gets the size value for this JP_Bag.
     * 
     * @return size
     */
    public java.lang.String getSize() {
        return size;
    }


    /**
     * Sets the size value for this JP_Bag.
     * 
     * @param size
     */
    public void setSize(java.lang.String size) {
        this.size = size;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Bag)) return false;
        JP_Bag other = (JP_Bag) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.relPaxes==null && other.getRelPaxes()==null) || 
             (this.relPaxes!=null &&
              java.util.Arrays.equals(this.relPaxes, other.getRelPaxes()))) &&
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            ((this.descriptions==null && other.getDescriptions()==null) || 
             (this.descriptions!=null &&
              java.util.Arrays.equals(this.descriptions, other.getDescriptions()))) &&
            ((this.baggageType==null && other.getBaggageType()==null) || 
             (this.baggageType!=null &&
              this.baggageType.equals(other.getBaggageType()))) &&
            this.quantity == other.getQuantity() &&
            this.weight == other.getWeight() &&
            ((this.size==null && other.getSize()==null) || 
             (this.size!=null &&
              this.size.equals(other.getSize())));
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
        if (getRelPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        if (getDescriptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDescriptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDescriptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getBaggageType() != null) {
            _hashCode += getBaggageType().hashCode();
        }
        _hashCode += getQuantity();
        _hashCode += getWeight();
        if (getSize() != null) {
            _hashCode += getSize().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Bag.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Bag"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("baggageType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BaggageType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaggageType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quantity");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Quantity"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("weight");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Weight"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("size");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Size"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPaxBag"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Descriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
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
