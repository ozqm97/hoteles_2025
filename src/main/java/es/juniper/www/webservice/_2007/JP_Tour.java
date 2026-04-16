/**
 * JP_Tour.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Tour  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private java.lang.String image;

    private es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo;

    private es.juniper.www.webservice._2007.JP_HotelOption[] hotelOptions;

    private java.lang.String code;  // attribute

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private java.lang.String ICode;  // attribute

    private boolean searchMore;  // attribute

    private int order;  // attribute

    public JP_Tour() {
    }

    public JP_Tour(
           java.lang.String name,
           java.lang.String description,
           java.lang.String image,
           es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo,
           es.juniper.www.webservice._2007.JP_HotelOption[] hotelOptions,
           java.lang.String code,
           java.util.Date start,
           java.util.Date end,
           java.lang.String ICode,
           boolean searchMore,
           int order) {
           this.name = name;
           this.description = description;
           this.image = image;
           this.hotelInfo = hotelInfo;
           this.hotelOptions = hotelOptions;
           this.code = code;
           this.start = start;
           this.end = end;
           this.ICode = ICode;
           this.searchMore = searchMore;
           this.order = order;
    }


    /**
     * Gets the name value for this JP_Tour.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_Tour.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_Tour.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_Tour.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the image value for this JP_Tour.
     * 
     * @return image
     */
    public java.lang.String getImage() {
        return image;
    }


    /**
     * Sets the image value for this JP_Tour.
     * 
     * @param image
     */
    public void setImage(java.lang.String image) {
        this.image = image;
    }


    /**
     * Gets the hotelInfo value for this JP_Tour.
     * 
     * @return hotelInfo
     */
    public es.juniper.www.webservice._2007.JP_HotelInfo getHotelInfo() {
        return hotelInfo;
    }


    /**
     * Sets the hotelInfo value for this JP_Tour.
     * 
     * @param hotelInfo
     */
    public void setHotelInfo(es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo) {
        this.hotelInfo = hotelInfo;
    }


    /**
     * Gets the hotelOptions value for this JP_Tour.
     * 
     * @return hotelOptions
     */
    public es.juniper.www.webservice._2007.JP_HotelOption[] getHotelOptions() {
        return hotelOptions;
    }


    /**
     * Sets the hotelOptions value for this JP_Tour.
     * 
     * @param hotelOptions
     */
    public void setHotelOptions(es.juniper.www.webservice._2007.JP_HotelOption[] hotelOptions) {
        this.hotelOptions = hotelOptions;
    }


    /**
     * Gets the code value for this JP_Tour.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Tour.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the start value for this JP_Tour.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_Tour.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_Tour.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_Tour.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the ICode value for this JP_Tour.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_Tour.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }


    /**
     * Gets the searchMore value for this JP_Tour.
     * 
     * @return searchMore
     */
    public boolean isSearchMore() {
        return searchMore;
    }


    /**
     * Sets the searchMore value for this JP_Tour.
     * 
     * @param searchMore
     */
    public void setSearchMore(boolean searchMore) {
        this.searchMore = searchMore;
    }


    /**
     * Gets the order value for this JP_Tour.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_Tour.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Tour)) return false;
        JP_Tour other = (JP_Tour) obj;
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
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            ((this.hotelInfo==null && other.getHotelInfo()==null) || 
             (this.hotelInfo!=null &&
              this.hotelInfo.equals(other.getHotelInfo()))) &&
            ((this.hotelOptions==null && other.getHotelOptions()==null) || 
             (this.hotelOptions!=null &&
              java.util.Arrays.equals(this.hotelOptions, other.getHotelOptions()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            ((this.ICode==null && other.getICode()==null) || 
             (this.ICode!=null &&
              this.ICode.equals(other.getICode()))) &&
            this.searchMore == other.isSearchMore() &&
            this.order == other.getOrder();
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
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        if (getHotelInfo() != null) {
            _hashCode += getHotelInfo().hashCode();
        }
        if (getHotelOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        if (getICode() != null) {
            _hashCode += getICode().hashCode();
        }
        _hashCode += (isSearchMore() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getOrder();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Tour.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Tour"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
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
        attrField.setFieldName("ICode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ICode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("searchMore");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SearchMore"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption"));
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
