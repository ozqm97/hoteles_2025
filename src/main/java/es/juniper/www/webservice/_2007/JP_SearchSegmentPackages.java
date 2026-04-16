/**
 * JP_SearchSegmentPackages.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentPackages  extends es.juniper.www.webservice._2007.JP_SearchSegmentBase  implements java.io.Serializable {
    private java.lang.String countryOfResidence;

    private java.lang.String[] packageCodes;

    private java.lang.String hotelName;

    private es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories;

    private java.lang.String[] suppliers;

    private int destinationZoneForHotel;  // attribute

    private es.juniper.www.webservice._2007.JP_ProductType productChangeType;  // attribute

    public JP_SearchSegmentPackages() {
    }

    public JP_SearchSegmentPackages(
           java.util.Date start,
           java.util.Date end,
           int originZone,
           java.lang.String JPDCode,
           int destinationZone,
           int destinationZoneForHotel,
           es.juniper.www.webservice._2007.JP_ProductType productChangeType,
           java.lang.String countryOfResidence,
           java.lang.String[] packageCodes,
           java.lang.String hotelName,
           es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories,
           java.lang.String[] suppliers) {
        super(
            start,
            end,
            originZone,
            JPDCode,
            destinationZone);
        this.destinationZoneForHotel = destinationZoneForHotel;
        this.productChangeType = productChangeType;
        this.countryOfResidence = countryOfResidence;
        this.packageCodes = packageCodes;
        this.hotelName = hotelName;
        this.hotelCategories = hotelCategories;
        this.suppliers = suppliers;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentPackages.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentPackages.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the packageCodes value for this JP_SearchSegmentPackages.
     * 
     * @return packageCodes
     */
    public java.lang.String[] getPackageCodes() {
        return packageCodes;
    }


    /**
     * Sets the packageCodes value for this JP_SearchSegmentPackages.
     * 
     * @param packageCodes
     */
    public void setPackageCodes(java.lang.String[] packageCodes) {
        this.packageCodes = packageCodes;
    }


    /**
     * Gets the hotelName value for this JP_SearchSegmentPackages.
     * 
     * @return hotelName
     */
    public java.lang.String getHotelName() {
        return hotelName;
    }


    /**
     * Sets the hotelName value for this JP_SearchSegmentPackages.
     * 
     * @param hotelName
     */
    public void setHotelName(java.lang.String hotelName) {
        this.hotelName = hotelName;
    }


    /**
     * Gets the hotelCategories value for this JP_SearchSegmentPackages.
     * 
     * @return hotelCategories
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory[] getHotelCategories() {
        return hotelCategories;
    }


    /**
     * Sets the hotelCategories value for this JP_SearchSegmentPackages.
     * 
     * @param hotelCategories
     */
    public void setHotelCategories(es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories) {
        this.hotelCategories = hotelCategories;
    }


    /**
     * Gets the suppliers value for this JP_SearchSegmentPackages.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_SearchSegmentPackages.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the destinationZoneForHotel value for this JP_SearchSegmentPackages.
     * 
     * @return destinationZoneForHotel
     */
    public int getDestinationZoneForHotel() {
        return destinationZoneForHotel;
    }


    /**
     * Sets the destinationZoneForHotel value for this JP_SearchSegmentPackages.
     * 
     * @param destinationZoneForHotel
     */
    public void setDestinationZoneForHotel(int destinationZoneForHotel) {
        this.destinationZoneForHotel = destinationZoneForHotel;
    }


    /**
     * Gets the productChangeType value for this JP_SearchSegmentPackages.
     * 
     * @return productChangeType
     */
    public es.juniper.www.webservice._2007.JP_ProductType getProductChangeType() {
        return productChangeType;
    }


    /**
     * Sets the productChangeType value for this JP_SearchSegmentPackages.
     * 
     * @param productChangeType
     */
    public void setProductChangeType(es.juniper.www.webservice._2007.JP_ProductType productChangeType) {
        this.productChangeType = productChangeType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentPackages)) return false;
        JP_SearchSegmentPackages other = (JP_SearchSegmentPackages) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              this.countryOfResidence.equals(other.getCountryOfResidence()))) &&
            ((this.packageCodes==null && other.getPackageCodes()==null) || 
             (this.packageCodes!=null &&
              java.util.Arrays.equals(this.packageCodes, other.getPackageCodes()))) &&
            ((this.hotelName==null && other.getHotelName()==null) || 
             (this.hotelName!=null &&
              this.hotelName.equals(other.getHotelName()))) &&
            ((this.hotelCategories==null && other.getHotelCategories()==null) || 
             (this.hotelCategories!=null &&
              java.util.Arrays.equals(this.hotelCategories, other.getHotelCategories()))) &&
            ((this.suppliers==null && other.getSuppliers()==null) || 
             (this.suppliers!=null &&
              java.util.Arrays.equals(this.suppliers, other.getSuppliers()))) &&
            this.destinationZoneForHotel == other.getDestinationZoneForHotel() &&
            ((this.productChangeType==null && other.getProductChangeType()==null) || 
             (this.productChangeType!=null &&
              this.productChangeType.equals(other.getProductChangeType())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getCountryOfResidence() != null) {
            _hashCode += getCountryOfResidence().hashCode();
        }
        if (getPackageCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackageCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackageCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelName() != null) {
            _hashCode += getHotelName().hashCode();
        }
        if (getHotelCategories() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelCategories());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelCategories(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSuppliers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getDestinationZoneForHotel();
        if (getProductChangeType() != null) {
            _hashCode += getProductChangeType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentPackages.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentPackages"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZoneForHotel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZoneForHotel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productChangeType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductChangeType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCode"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCategories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCategories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCategory"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Suppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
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
