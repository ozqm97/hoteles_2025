/**
 * JP_CruiseData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseData  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Description description;

    private es.juniper.www.webservice._2007.JP_Description longDescription;

    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong;

    private es.juniper.www.webservice._2007.JP_Ship ship;

    private es.juniper.www.webservice._2007.JP_CruiseCategory[] categories;

    private java.lang.String code;  // attribute

    public JP_CruiseData() {
    }

    public JP_CruiseData(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Description description,
           es.juniper.www.webservice._2007.JP_Description longDescription,
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong,
           es.juniper.www.webservice._2007.JP_Ship ship,
           es.juniper.www.webservice._2007.JP_CruiseCategory[] categories,
           java.lang.String code) {
           this.name = name;
           this.description = description;
           this.longDescription = longDescription;
           this.images = images;
           this.imagesLong = imagesLong;
           this.ship = ship;
           this.categories = categories;
           this.code = code;
    }


    /**
     * Gets the name value for this JP_CruiseData.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CruiseData.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_CruiseData.
     * 
     * @return description
     */
    public es.juniper.www.webservice._2007.JP_Description getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_CruiseData.
     * 
     * @param description
     */
    public void setDescription(es.juniper.www.webservice._2007.JP_Description description) {
        this.description = description;
    }


    /**
     * Gets the longDescription value for this JP_CruiseData.
     * 
     * @return longDescription
     */
    public es.juniper.www.webservice._2007.JP_Description getLongDescription() {
        return longDescription;
    }


    /**
     * Sets the longDescription value for this JP_CruiseData.
     * 
     * @param longDescription
     */
    public void setLongDescription(es.juniper.www.webservice._2007.JP_Description longDescription) {
        this.longDescription = longDescription;
    }


    /**
     * Gets the images value for this JP_CruiseData.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_CruiseData.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the imagesLong value for this JP_CruiseData.
     * 
     * @return imagesLong
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImagesLong() {
        return imagesLong;
    }


    /**
     * Sets the imagesLong value for this JP_CruiseData.
     * 
     * @param imagesLong
     */
    public void setImagesLong(es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong) {
        this.imagesLong = imagesLong;
    }


    /**
     * Gets the ship value for this JP_CruiseData.
     * 
     * @return ship
     */
    public es.juniper.www.webservice._2007.JP_Ship getShip() {
        return ship;
    }


    /**
     * Sets the ship value for this JP_CruiseData.
     * 
     * @param ship
     */
    public void setShip(es.juniper.www.webservice._2007.JP_Ship ship) {
        this.ship = ship;
    }


    /**
     * Gets the categories value for this JP_CruiseData.
     * 
     * @return categories
     */
    public es.juniper.www.webservice._2007.JP_CruiseCategory[] getCategories() {
        return categories;
    }


    /**
     * Sets the categories value for this JP_CruiseData.
     * 
     * @param categories
     */
    public void setCategories(es.juniper.www.webservice._2007.JP_CruiseCategory[] categories) {
        this.categories = categories;
    }


    /**
     * Gets the code value for this JP_CruiseData.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_CruiseData.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseData)) return false;
        JP_CruiseData other = (JP_CruiseData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.longDescription==null && other.getLongDescription()==null) || 
             (this.longDescription!=null &&
              this.longDescription.equals(other.getLongDescription()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.imagesLong==null && other.getImagesLong()==null) || 
             (this.imagesLong!=null &&
              java.util.Arrays.equals(this.imagesLong, other.getImagesLong()))) &&
            ((this.ship==null && other.getShip()==null) || 
             (this.ship!=null &&
              this.ship.equals(other.getShip()))) &&
            ((this.categories==null && other.getCategories()==null) || 
             (this.categories!=null &&
              java.util.Arrays.equals(this.categories, other.getCategories()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getLongDescription() != null) {
            _hashCode += getLongDescription().hashCode();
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
        if (getShip() != null) {
            _hashCode += getShip().hashCode();
        }
        if (getCategories() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCategories());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCategories(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseData"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
        elemField.setFieldName("longDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "LongDescription"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ship");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ship"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Categories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Category"));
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
