/**
 * JP_CruiseCategory.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseCategory  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_CruiseAdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_CruiseCabin[] cabins;

    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Description description;

    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong;

    private java.lang.String code;  // attribute

    private java.lang.String deckLoc;  // attribute

    private java.lang.String selectionCode;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_CruiseCategory() {
    }

    public JP_CruiseCategory(
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_CruiseAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_CruiseCabin[] cabins,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Description description,
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong,
           java.lang.String code,
           java.lang.String deckLoc,
           java.lang.String selectionCode,
           java.lang.String ratePlanCode) {
           this.prices = prices;
           this.additionalElements = additionalElements;
           this.cabins = cabins;
           this.name = name;
           this.description = description;
           this.images = images;
           this.imagesLong = imagesLong;
           this.code = code;
           this.deckLoc = deckLoc;
           this.selectionCode = selectionCode;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the prices value for this JP_CruiseCategory.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_CruiseCategory.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the additionalElements value for this JP_CruiseCategory.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_CruiseAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_CruiseCategory.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_CruiseAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the cabins value for this JP_CruiseCategory.
     * 
     * @return cabins
     */
    public es.juniper.www.webservice._2007.JP_CruiseCabin[] getCabins() {
        return cabins;
    }


    /**
     * Sets the cabins value for this JP_CruiseCategory.
     * 
     * @param cabins
     */
    public void setCabins(es.juniper.www.webservice._2007.JP_CruiseCabin[] cabins) {
        this.cabins = cabins;
    }


    /**
     * Gets the name value for this JP_CruiseCategory.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CruiseCategory.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_CruiseCategory.
     * 
     * @return description
     */
    public es.juniper.www.webservice._2007.JP_Description getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_CruiseCategory.
     * 
     * @param description
     */
    public void setDescription(es.juniper.www.webservice._2007.JP_Description description) {
        this.description = description;
    }


    /**
     * Gets the images value for this JP_CruiseCategory.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_CruiseCategory.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the imagesLong value for this JP_CruiseCategory.
     * 
     * @return imagesLong
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImagesLong() {
        return imagesLong;
    }


    /**
     * Sets the imagesLong value for this JP_CruiseCategory.
     * 
     * @param imagesLong
     */
    public void setImagesLong(es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong) {
        this.imagesLong = imagesLong;
    }


    /**
     * Gets the code value for this JP_CruiseCategory.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_CruiseCategory.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the deckLoc value for this JP_CruiseCategory.
     * 
     * @return deckLoc
     */
    public java.lang.String getDeckLoc() {
        return deckLoc;
    }


    /**
     * Sets the deckLoc value for this JP_CruiseCategory.
     * 
     * @param deckLoc
     */
    public void setDeckLoc(java.lang.String deckLoc) {
        this.deckLoc = deckLoc;
    }


    /**
     * Gets the selectionCode value for this JP_CruiseCategory.
     * 
     * @return selectionCode
     */
    public java.lang.String getSelectionCode() {
        return selectionCode;
    }


    /**
     * Sets the selectionCode value for this JP_CruiseCategory.
     * 
     * @param selectionCode
     */
    public void setSelectionCode(java.lang.String selectionCode) {
        this.selectionCode = selectionCode;
    }


    /**
     * Gets the ratePlanCode value for this JP_CruiseCategory.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_CruiseCategory.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseCategory)) return false;
        JP_CruiseCategory other = (JP_CruiseCategory) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.cabins==null && other.getCabins()==null) || 
             (this.cabins!=null &&
              java.util.Arrays.equals(this.cabins, other.getCabins()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.imagesLong==null && other.getImagesLong()==null) || 
             (this.imagesLong!=null &&
              java.util.Arrays.equals(this.imagesLong, other.getImagesLong()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.deckLoc==null && other.getDeckLoc()==null) || 
             (this.deckLoc!=null &&
              this.deckLoc.equals(other.getDeckLoc()))) &&
            ((this.selectionCode==null && other.getSelectionCode()==null) || 
             (this.selectionCode!=null &&
              this.selectionCode.equals(other.getSelectionCode()))) &&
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
        if (getCabins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCabins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCabins(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getImages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getImagesLong() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImagesLong());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImagesLong(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getDeckLoc() != null) {
            _hashCode += getDeckLoc().hashCode();
        }
        if (getSelectionCode() != null) {
            _hashCode += getSelectionCode().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseCategory.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCategory"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("deckLoc");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DeckLoc"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("selectionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SelectionCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cabins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cabins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cabin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("imagesLong");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ImagesLong"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ImageLong"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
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
