/**
 * JP_Ship.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Ship  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Shipping shipping;

    private es.juniper.www.webservice._2007.JP_Description description;

    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong;

    private es.juniper.www.webservice._2007.JP_CruiseList[] cruises;

    private es.juniper.www.webservice._2007.JP_Overview[] overview;

    private java.lang.String tipstandards;

    private es.juniper.www.webservice._2007.JP_CruiseServices serv;

    private es.juniper.www.webservice._2007.JP_CruiseSportServices sport;

    private es.juniper.www.webservice._2007.JP_CruiseChildServices nin;

    private es.juniper.www.webservice._2007.JP_CruiseCabinServices cabin;

    private java.lang.String code;  // attribute

    public JP_Ship() {
    }

    public JP_Ship(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Shipping shipping,
           es.juniper.www.webservice._2007.JP_Description description,
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong,
           es.juniper.www.webservice._2007.JP_CruiseList[] cruises,
           es.juniper.www.webservice._2007.JP_Overview[] overview,
           java.lang.String tipstandards,
           es.juniper.www.webservice._2007.JP_CruiseServices serv,
           es.juniper.www.webservice._2007.JP_CruiseSportServices sport,
           es.juniper.www.webservice._2007.JP_CruiseChildServices nin,
           es.juniper.www.webservice._2007.JP_CruiseCabinServices cabin,
           java.lang.String code) {
           this.name = name;
           this.shipping = shipping;
           this.description = description;
           this.images = images;
           this.imagesLong = imagesLong;
           this.cruises = cruises;
           this.overview = overview;
           this.tipstandards = tipstandards;
           this.serv = serv;
           this.sport = sport;
           this.nin = nin;
           this.cabin = cabin;
           this.code = code;
    }


    /**
     * Gets the name value for this JP_Ship.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_Ship.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the shipping value for this JP_Ship.
     * 
     * @return shipping
     */
    public es.juniper.www.webservice._2007.JP_Shipping getShipping() {
        return shipping;
    }


    /**
     * Sets the shipping value for this JP_Ship.
     * 
     * @param shipping
     */
    public void setShipping(es.juniper.www.webservice._2007.JP_Shipping shipping) {
        this.shipping = shipping;
    }


    /**
     * Gets the description value for this JP_Ship.
     * 
     * @return description
     */
    public es.juniper.www.webservice._2007.JP_Description getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_Ship.
     * 
     * @param description
     */
    public void setDescription(es.juniper.www.webservice._2007.JP_Description description) {
        this.description = description;
    }


    /**
     * Gets the images value for this JP_Ship.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_Ship.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the imagesLong value for this JP_Ship.
     * 
     * @return imagesLong
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImagesLong() {
        return imagesLong;
    }


    /**
     * Sets the imagesLong value for this JP_Ship.
     * 
     * @param imagesLong
     */
    public void setImagesLong(es.juniper.www.webservice._2007.JP_ImageLong[] imagesLong) {
        this.imagesLong = imagesLong;
    }


    /**
     * Gets the cruises value for this JP_Ship.
     * 
     * @return cruises
     */
    public es.juniper.www.webservice._2007.JP_CruiseList[] getCruises() {
        return cruises;
    }


    /**
     * Sets the cruises value for this JP_Ship.
     * 
     * @param cruises
     */
    public void setCruises(es.juniper.www.webservice._2007.JP_CruiseList[] cruises) {
        this.cruises = cruises;
    }

    public es.juniper.www.webservice._2007.JP_CruiseList getCruises(int i) {
        return this.cruises[i];
    }

    public void setCruises(int i, es.juniper.www.webservice._2007.JP_CruiseList _value) {
        this.cruises[i] = _value;
    }


    /**
     * Gets the overview value for this JP_Ship.
     * 
     * @return overview
     */
    public es.juniper.www.webservice._2007.JP_Overview[] getOverview() {
        return overview;
    }


    /**
     * Sets the overview value for this JP_Ship.
     * 
     * @param overview
     */
    public void setOverview(es.juniper.www.webservice._2007.JP_Overview[] overview) {
        this.overview = overview;
    }

    public es.juniper.www.webservice._2007.JP_Overview getOverview(int i) {
        return this.overview[i];
    }

    public void setOverview(int i, es.juniper.www.webservice._2007.JP_Overview _value) {
        this.overview[i] = _value;
    }


    /**
     * Gets the tipstandards value for this JP_Ship.
     * 
     * @return tipstandards
     */
    public java.lang.String getTipstandards() {
        return tipstandards;
    }


    /**
     * Sets the tipstandards value for this JP_Ship.
     * 
     * @param tipstandards
     */
    public void setTipstandards(java.lang.String tipstandards) {
        this.tipstandards = tipstandards;
    }


    /**
     * Gets the serv value for this JP_Ship.
     * 
     * @return serv
     */
    public es.juniper.www.webservice._2007.JP_CruiseServices getServ() {
        return serv;
    }


    /**
     * Sets the serv value for this JP_Ship.
     * 
     * @param serv
     */
    public void setServ(es.juniper.www.webservice._2007.JP_CruiseServices serv) {
        this.serv = serv;
    }


    /**
     * Gets the sport value for this JP_Ship.
     * 
     * @return sport
     */
    public es.juniper.www.webservice._2007.JP_CruiseSportServices getSport() {
        return sport;
    }


    /**
     * Sets the sport value for this JP_Ship.
     * 
     * @param sport
     */
    public void setSport(es.juniper.www.webservice._2007.JP_CruiseSportServices sport) {
        this.sport = sport;
    }


    /**
     * Gets the nin value for this JP_Ship.
     * 
     * @return nin
     */
    public es.juniper.www.webservice._2007.JP_CruiseChildServices getNin() {
        return nin;
    }


    /**
     * Sets the nin value for this JP_Ship.
     * 
     * @param nin
     */
    public void setNin(es.juniper.www.webservice._2007.JP_CruiseChildServices nin) {
        this.nin = nin;
    }


    /**
     * Gets the cabin value for this JP_Ship.
     * 
     * @return cabin
     */
    public es.juniper.www.webservice._2007.JP_CruiseCabinServices getCabin() {
        return cabin;
    }


    /**
     * Sets the cabin value for this JP_Ship.
     * 
     * @param cabin
     */
    public void setCabin(es.juniper.www.webservice._2007.JP_CruiseCabinServices cabin) {
        this.cabin = cabin;
    }


    /**
     * Gets the code value for this JP_Ship.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Ship.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Ship)) return false;
        JP_Ship other = (JP_Ship) obj;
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
            ((this.shipping==null && other.getShipping()==null) || 
             (this.shipping!=null &&
              this.shipping.equals(other.getShipping()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.imagesLong==null && other.getImagesLong()==null) || 
             (this.imagesLong!=null &&
              java.util.Arrays.equals(this.imagesLong, other.getImagesLong()))) &&
            ((this.cruises==null && other.getCruises()==null) || 
             (this.cruises!=null &&
              java.util.Arrays.equals(this.cruises, other.getCruises()))) &&
            ((this.overview==null && other.getOverview()==null) || 
             (this.overview!=null &&
              java.util.Arrays.equals(this.overview, other.getOverview()))) &&
            ((this.tipstandards==null && other.getTipstandards()==null) || 
             (this.tipstandards!=null &&
              this.tipstandards.equals(other.getTipstandards()))) &&
            ((this.serv==null && other.getServ()==null) || 
             (this.serv!=null &&
              this.serv.equals(other.getServ()))) &&
            ((this.sport==null && other.getSport()==null) || 
             (this.sport!=null &&
              this.sport.equals(other.getSport()))) &&
            ((this.nin==null && other.getNin()==null) || 
             (this.nin!=null &&
              this.nin.equals(other.getNin()))) &&
            ((this.cabin==null && other.getCabin()==null) || 
             (this.cabin!=null &&
              this.cabin.equals(other.getCabin()))) &&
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
        if (getShipping() != null) {
            _hashCode += getShipping().hashCode();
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
        if (getCruises() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruises());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruises(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOverview() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOverview());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOverview(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTipstandards() != null) {
            _hashCode += getTipstandards().hashCode();
        }
        if (getServ() != null) {
            _hashCode += getServ().hashCode();
        }
        if (getSport() != null) {
            _hashCode += getSport().hashCode();
        }
        if (getNin() != null) {
            _hashCode += getNin().hashCode();
        }
        if (getCabin() != null) {
            _hashCode += getCabin().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Ship.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship"));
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
        elemField.setFieldName("shipping");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Shipping"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Shipping"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruises");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cruises"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("overview");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Overview"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Overview"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tipstandards");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Tipstandards"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serv");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Serv"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseServices"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sport");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Sport"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSportServices"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Nin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseChildServices"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cabin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cabin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabinServices"));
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
