/**
 * JP_ContentProvider.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ContentProvider  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ImageLong[] images;

    private es.juniper.www.webservice._2007.JP_MultimediaContent[] multimediaContents;

    private es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory;

    private java.lang.String code;  // attribute

    private java.lang.String externalCode;  // attribute

    public JP_ContentProvider() {
    }

    public JP_ContentProvider(
           es.juniper.www.webservice._2007.JP_ImageLong[] images,
           es.juniper.www.webservice._2007.JP_MultimediaContent[] multimediaContents,
           es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory,
           java.lang.String code,
           java.lang.String externalCode) {
           this.images = images;
           this.multimediaContents = multimediaContents;
           this.hotelCategory = hotelCategory;
           this.code = code;
           this.externalCode = externalCode;
    }


    /**
     * Gets the images value for this JP_ContentProvider.
     * 
     * @return images
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_ContentProvider.
     * 
     * @param images
     */
    public void setImages(es.juniper.www.webservice._2007.JP_ImageLong[] images) {
        this.images = images;
    }


    /**
     * Gets the multimediaContents value for this JP_ContentProvider.
     * 
     * @return multimediaContents
     */
    public es.juniper.www.webservice._2007.JP_MultimediaContent[] getMultimediaContents() {
        return multimediaContents;
    }


    /**
     * Sets the multimediaContents value for this JP_ContentProvider.
     * 
     * @param multimediaContents
     */
    public void setMultimediaContents(es.juniper.www.webservice._2007.JP_MultimediaContent[] multimediaContents) {
        this.multimediaContents = multimediaContents;
    }


    /**
     * Gets the hotelCategory value for this JP_ContentProvider.
     * 
     * @return hotelCategory
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory getHotelCategory() {
        return hotelCategory;
    }


    /**
     * Sets the hotelCategory value for this JP_ContentProvider.
     * 
     * @param hotelCategory
     */
    public void setHotelCategory(es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory) {
        this.hotelCategory = hotelCategory;
    }


    /**
     * Gets the code value for this JP_ContentProvider.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ContentProvider.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the externalCode value for this JP_ContentProvider.
     * 
     * @return externalCode
     */
    public java.lang.String getExternalCode() {
        return externalCode;
    }


    /**
     * Sets the externalCode value for this JP_ContentProvider.
     * 
     * @param externalCode
     */
    public void setExternalCode(java.lang.String externalCode) {
        this.externalCode = externalCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ContentProvider)) return false;
        JP_ContentProvider other = (JP_ContentProvider) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.multimediaContents==null && other.getMultimediaContents()==null) || 
             (this.multimediaContents!=null &&
              java.util.Arrays.equals(this.multimediaContents, other.getMultimediaContents()))) &&
            ((this.hotelCategory==null && other.getHotelCategory()==null) || 
             (this.hotelCategory!=null &&
              this.hotelCategory.equals(other.getHotelCategory()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.externalCode==null && other.getExternalCode()==null) || 
             (this.externalCode!=null &&
              this.externalCode.equals(other.getExternalCode())));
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
        if (getMultimediaContents() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMultimediaContents());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMultimediaContents(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelCategory() != null) {
            _hashCode += getHotelCategory().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getExternalCode() != null) {
            _hashCode += getExternalCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ContentProvider.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentProvider"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("externalCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ExternalCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ImageLong"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("multimediaContents");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MultimediaContents"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MultimediaContent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MultimediaContent"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCategory");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCategory"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCategory"));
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
