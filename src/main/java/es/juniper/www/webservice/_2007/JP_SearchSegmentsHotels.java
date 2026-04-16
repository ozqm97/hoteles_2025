/**
 * JP_SearchSegmentsHotels.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsHotels  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentHotels searchSegmentHotels;

    private java.lang.Integer nights;

    private java.lang.String[] suppliers;

    private java.lang.String[] hotelCodes;

    private java.lang.String hotelName;

    private java.lang.String countryOfResidence;

    private es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories;

    private es.juniper.www.webservice._2007.JP_HotelType[] hotelTypes;

    private es.juniper.www.webservice._2007.JP_PropertyType[] propertyTypes;

    private es.juniper.www.webservice._2007.JP_Board[] boards;

    private es.juniper.www.webservice._2007.JP_SupplementHotelType[] supplementTypes;

    private java.lang.String infoSource;

    private java.lang.String productClass;

    private java.lang.String[] promoCodes;

    private es.juniper.www.webservice._2007.JP_SearchSegmentsHotelsPaymentType paymentType;

    private es.juniper.www.webservice._2007.JP_PackageContracts packageContracts;

    private es.juniper.www.webservice._2007.JP_DailyHotelContract[] dailyContracts;

    public JP_SearchSegmentsHotels() {
    }

    public JP_SearchSegmentsHotels(
           es.juniper.www.webservice._2007.JP_SearchSegmentHotels searchSegmentHotels,
           java.lang.Integer nights,
           java.lang.String[] suppliers,
           java.lang.String[] hotelCodes,
           java.lang.String hotelName,
           java.lang.String countryOfResidence,
           es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories,
           es.juniper.www.webservice._2007.JP_HotelType[] hotelTypes,
           es.juniper.www.webservice._2007.JP_PropertyType[] propertyTypes,
           es.juniper.www.webservice._2007.JP_Board[] boards,
           es.juniper.www.webservice._2007.JP_SupplementHotelType[] supplementTypes,
           java.lang.String infoSource,
           java.lang.String productClass,
           java.lang.String[] promoCodes,
           es.juniper.www.webservice._2007.JP_SearchSegmentsHotelsPaymentType paymentType,
           es.juniper.www.webservice._2007.JP_PackageContracts packageContracts,
           es.juniper.www.webservice._2007.JP_DailyHotelContract[] dailyContracts) {
           this.searchSegmentHotels = searchSegmentHotels;
           this.nights = nights;
           this.suppliers = suppliers;
           this.hotelCodes = hotelCodes;
           this.hotelName = hotelName;
           this.countryOfResidence = countryOfResidence;
           this.hotelCategories = hotelCategories;
           this.hotelTypes = hotelTypes;
           this.propertyTypes = propertyTypes;
           this.boards = boards;
           this.supplementTypes = supplementTypes;
           this.infoSource = infoSource;
           this.productClass = productClass;
           this.promoCodes = promoCodes;
           this.paymentType = paymentType;
           this.packageContracts = packageContracts;
           this.dailyContracts = dailyContracts;
    }


    /**
     * Gets the searchSegmentHotels value for this JP_SearchSegmentsHotels.
     * 
     * @return searchSegmentHotels
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentHotels getSearchSegmentHotels() {
        return searchSegmentHotels;
    }


    /**
     * Sets the searchSegmentHotels value for this JP_SearchSegmentsHotels.
     * 
     * @param searchSegmentHotels
     */
    public void setSearchSegmentHotels(es.juniper.www.webservice._2007.JP_SearchSegmentHotels searchSegmentHotels) {
        this.searchSegmentHotels = searchSegmentHotels;
    }


    /**
     * Gets the nights value for this JP_SearchSegmentsHotels.
     * 
     * @return nights
     */
    public java.lang.Integer getNights() {
        return nights;
    }


    /**
     * Sets the nights value for this JP_SearchSegmentsHotels.
     * 
     * @param nights
     */
    public void setNights(java.lang.Integer nights) {
        this.nights = nights;
    }


    /**
     * Gets the suppliers value for this JP_SearchSegmentsHotels.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_SearchSegmentsHotels.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the hotelCodes value for this JP_SearchSegmentsHotels.
     * 
     * @return hotelCodes
     */
    public java.lang.String[] getHotelCodes() {
        return hotelCodes;
    }


    /**
     * Sets the hotelCodes value for this JP_SearchSegmentsHotels.
     * 
     * @param hotelCodes
     */
    public void setHotelCodes(java.lang.String[] hotelCodes) {
        this.hotelCodes = hotelCodes;
    }


    /**
     * Gets the hotelName value for this JP_SearchSegmentsHotels.
     * 
     * @return hotelName
     */
    public java.lang.String getHotelName() {
        return hotelName;
    }


    /**
     * Sets the hotelName value for this JP_SearchSegmentsHotels.
     * 
     * @param hotelName
     */
    public void setHotelName(java.lang.String hotelName) {
        this.hotelName = hotelName;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentsHotels.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentsHotels.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the hotelCategories value for this JP_SearchSegmentsHotels.
     * 
     * @return hotelCategories
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory[] getHotelCategories() {
        return hotelCategories;
    }


    /**
     * Sets the hotelCategories value for this JP_SearchSegmentsHotels.
     * 
     * @param hotelCategories
     */
    public void setHotelCategories(es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories) {
        this.hotelCategories = hotelCategories;
    }


    /**
     * Gets the hotelTypes value for this JP_SearchSegmentsHotels.
     * 
     * @return hotelTypes
     */
    public es.juniper.www.webservice._2007.JP_HotelType[] getHotelTypes() {
        return hotelTypes;
    }


    /**
     * Sets the hotelTypes value for this JP_SearchSegmentsHotels.
     * 
     * @param hotelTypes
     */
    public void setHotelTypes(es.juniper.www.webservice._2007.JP_HotelType[] hotelTypes) {
        this.hotelTypes = hotelTypes;
    }


    /**
     * Gets the propertyTypes value for this JP_SearchSegmentsHotels.
     * 
     * @return propertyTypes
     */
    public es.juniper.www.webservice._2007.JP_PropertyType[] getPropertyTypes() {
        return propertyTypes;
    }


    /**
     * Sets the propertyTypes value for this JP_SearchSegmentsHotels.
     * 
     * @param propertyTypes
     */
    public void setPropertyTypes(es.juniper.www.webservice._2007.JP_PropertyType[] propertyTypes) {
        this.propertyTypes = propertyTypes;
    }


    /**
     * Gets the boards value for this JP_SearchSegmentsHotels.
     * 
     * @return boards
     */
    public es.juniper.www.webservice._2007.JP_Board[] getBoards() {
        return boards;
    }


    /**
     * Sets the boards value for this JP_SearchSegmentsHotels.
     * 
     * @param boards
     */
    public void setBoards(es.juniper.www.webservice._2007.JP_Board[] boards) {
        this.boards = boards;
    }


    /**
     * Gets the supplementTypes value for this JP_SearchSegmentsHotels.
     * 
     * @return supplementTypes
     */
    public es.juniper.www.webservice._2007.JP_SupplementHotelType[] getSupplementTypes() {
        return supplementTypes;
    }


    /**
     * Sets the supplementTypes value for this JP_SearchSegmentsHotels.
     * 
     * @param supplementTypes
     */
    public void setSupplementTypes(es.juniper.www.webservice._2007.JP_SupplementHotelType[] supplementTypes) {
        this.supplementTypes = supplementTypes;
    }


    /**
     * Gets the infoSource value for this JP_SearchSegmentsHotels.
     * 
     * @return infoSource
     */
    public java.lang.String getInfoSource() {
        return infoSource;
    }


    /**
     * Sets the infoSource value for this JP_SearchSegmentsHotels.
     * 
     * @param infoSource
     */
    public void setInfoSource(java.lang.String infoSource) {
        this.infoSource = infoSource;
    }


    /**
     * Gets the productClass value for this JP_SearchSegmentsHotels.
     * 
     * @return productClass
     */
    public java.lang.String getProductClass() {
        return productClass;
    }


    /**
     * Sets the productClass value for this JP_SearchSegmentsHotels.
     * 
     * @param productClass
     */
    public void setProductClass(java.lang.String productClass) {
        this.productClass = productClass;
    }


    /**
     * Gets the promoCodes value for this JP_SearchSegmentsHotels.
     * 
     * @return promoCodes
     */
    public java.lang.String[] getPromoCodes() {
        return promoCodes;
    }


    /**
     * Sets the promoCodes value for this JP_SearchSegmentsHotels.
     * 
     * @param promoCodes
     */
    public void setPromoCodes(java.lang.String[] promoCodes) {
        this.promoCodes = promoCodes;
    }


    /**
     * Gets the paymentType value for this JP_SearchSegmentsHotels.
     * 
     * @return paymentType
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsHotelsPaymentType getPaymentType() {
        return paymentType;
    }


    /**
     * Sets the paymentType value for this JP_SearchSegmentsHotels.
     * 
     * @param paymentType
     */
    public void setPaymentType(es.juniper.www.webservice._2007.JP_SearchSegmentsHotelsPaymentType paymentType) {
        this.paymentType = paymentType;
    }


    /**
     * Gets the packageContracts value for this JP_SearchSegmentsHotels.
     * 
     * @return packageContracts
     */
    public es.juniper.www.webservice._2007.JP_PackageContracts getPackageContracts() {
        return packageContracts;
    }


    /**
     * Sets the packageContracts value for this JP_SearchSegmentsHotels.
     * 
     * @param packageContracts
     */
    public void setPackageContracts(es.juniper.www.webservice._2007.JP_PackageContracts packageContracts) {
        this.packageContracts = packageContracts;
    }


    /**
     * Gets the dailyContracts value for this JP_SearchSegmentsHotels.
     * 
     * @return dailyContracts
     */
    public es.juniper.www.webservice._2007.JP_DailyHotelContract[] getDailyContracts() {
        return dailyContracts;
    }


    /**
     * Sets the dailyContracts value for this JP_SearchSegmentsHotels.
     * 
     * @param dailyContracts
     */
    public void setDailyContracts(es.juniper.www.webservice._2007.JP_DailyHotelContract[] dailyContracts) {
        this.dailyContracts = dailyContracts;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsHotels)) return false;
        JP_SearchSegmentsHotels other = (JP_SearchSegmentsHotels) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentHotels==null && other.getSearchSegmentHotels()==null) || 
             (this.searchSegmentHotels!=null &&
              this.searchSegmentHotels.equals(other.getSearchSegmentHotels()))) &&
            ((this.nights==null && other.getNights()==null) || 
             (this.nights!=null &&
              this.nights.equals(other.getNights()))) &&
            ((this.suppliers==null && other.getSuppliers()==null) || 
             (this.suppliers!=null &&
              java.util.Arrays.equals(this.suppliers, other.getSuppliers()))) &&
            ((this.hotelCodes==null && other.getHotelCodes()==null) || 
             (this.hotelCodes!=null &&
              java.util.Arrays.equals(this.hotelCodes, other.getHotelCodes()))) &&
            ((this.hotelName==null && other.getHotelName()==null) || 
             (this.hotelName!=null &&
              this.hotelName.equals(other.getHotelName()))) &&
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              this.countryOfResidence.equals(other.getCountryOfResidence()))) &&
            ((this.hotelCategories==null && other.getHotelCategories()==null) || 
             (this.hotelCategories!=null &&
              java.util.Arrays.equals(this.hotelCategories, other.getHotelCategories()))) &&
            ((this.hotelTypes==null && other.getHotelTypes()==null) || 
             (this.hotelTypes!=null &&
              java.util.Arrays.equals(this.hotelTypes, other.getHotelTypes()))) &&
            ((this.propertyTypes==null && other.getPropertyTypes()==null) || 
             (this.propertyTypes!=null &&
              java.util.Arrays.equals(this.propertyTypes, other.getPropertyTypes()))) &&
            ((this.boards==null && other.getBoards()==null) || 
             (this.boards!=null &&
              java.util.Arrays.equals(this.boards, other.getBoards()))) &&
            ((this.supplementTypes==null && other.getSupplementTypes()==null) || 
             (this.supplementTypes!=null &&
              java.util.Arrays.equals(this.supplementTypes, other.getSupplementTypes()))) &&
            ((this.infoSource==null && other.getInfoSource()==null) || 
             (this.infoSource!=null &&
              this.infoSource.equals(other.getInfoSource()))) &&
            ((this.productClass==null && other.getProductClass()==null) || 
             (this.productClass!=null &&
              this.productClass.equals(other.getProductClass()))) &&
            ((this.promoCodes==null && other.getPromoCodes()==null) || 
             (this.promoCodes!=null &&
              java.util.Arrays.equals(this.promoCodes, other.getPromoCodes()))) &&
            ((this.paymentType==null && other.getPaymentType()==null) || 
             (this.paymentType!=null &&
              this.paymentType.equals(other.getPaymentType()))) &&
            ((this.packageContracts==null && other.getPackageContracts()==null) || 
             (this.packageContracts!=null &&
              this.packageContracts.equals(other.getPackageContracts()))) &&
            ((this.dailyContracts==null && other.getDailyContracts()==null) || 
             (this.dailyContracts!=null &&
              java.util.Arrays.equals(this.dailyContracts, other.getDailyContracts())));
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
        if (getSearchSegmentHotels() != null) {
            _hashCode += getSearchSegmentHotels().hashCode();
        }
        if (getNights() != null) {
            _hashCode += getNights().hashCode();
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
        if (getHotelCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelName() != null) {
            _hashCode += getHotelName().hashCode();
        }
        if (getCountryOfResidence() != null) {
            _hashCode += getCountryOfResidence().hashCode();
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
        if (getHotelTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPropertyTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPropertyTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPropertyTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getBoards() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBoards());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBoards(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSupplementTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplementTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplementTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInfoSource() != null) {
            _hashCode += getInfoSource().hashCode();
        }
        if (getProductClass() != null) {
            _hashCode += getProductClass().hashCode();
        }
        if (getPromoCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPromoCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPromoCodes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPaymentType() != null) {
            _hashCode += getPaymentType().hashCode();
        }
        if (getPackageContracts() != null) {
            _hashCode += getPackageContracts().hashCode();
        }
        if (getDailyContracts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDailyContracts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDailyContracts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsHotels.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsHotels"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentHotels");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentHotels"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentHotels"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Nights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Suppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCode"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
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
        elemField.setFieldName("hotelTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("propertyTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PropertyTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PropertyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PropertyType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("boards");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Boards"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Board"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplementTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementHotelType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("infoSource");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InfoSource"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productClass");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductClass"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promoCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PromoCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PromoCode"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paymentType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_SearchSegmentsHotels>PaymentType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageContracts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageContracts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContracts"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dailyContracts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DailyContracts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_DailyHotelContract"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DailyContract"));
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
